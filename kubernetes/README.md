# Food Ordering System - Local Infrastructure Setup

Este repositorio contem a infraestrutura e configuracao local baseada em Kubernetes para rodar o Food Ordering System. O ambiente utiliza Helm para o Confluent Kafka, e arquivos de manifestos YAML para provisionar o PostgreSQL, o cliente do Kafka e os microsservicos.

## Pre-requisitos

Certifique-se de ter as seguintes ferramentas instaladas e configuradas na sua maquina:
- [Docker Desktop](https://www.docker.com/products/docker-desktop/) (ou Minikube/Kind) com Kubernetes ativado.
- [kubectl](https://kubernetes.io/docs/tasks/tools/) configurado para o seu cluster local.
- [Helm](https://helm.sh/docs/intro/install/) instalado.
- Git.

---

## Passo a Passo para Subir o Ambiente

Siga os passos abaixo na ordem para garantir que a infraestrutura suba corretamente antes das aplicacoes tentarem se conectar.

### 1. Clonar o Chart do Confluent Kafka
Primeiro, clone o repositorio oficial de charts Helm da Confluent:
git clone https://github.com/confluentinc/cp-helm-charts

### 2. Instalar o Kafka via Helm
Acesse o diretorio clonado ou aponte diretamente para a pasta no momento da instalacao. Para instalar a versao 0.6.0 do Kafka no seu cluster local, execute:
helm install local-confluent-kafka ./cp-helm-charts --version 0.6.0

> Nota: Aguarde alguns minutos ate que todos os pods do Zookeeper e Kafka estejam com o status Running e Ready. Verifique com kubectl get pods -w.

### 3. Banco de Dados (PostgreSQL)
Suba o deployment e o servico do PostgreSQL:
kubectl apply -f postgres-deployment.yml

### 4. Cliente Kafka (Para criacao de topicos)
Suba o pod cliente que usaremos para gerenciar os topicos do Kafka:
kubectl apply -f kafka-client.yml

### 5. Criar os Topicos do Kafka
Como o comando kubectl cp pode apresentar instabilidade com arquivos .sh em alguns terminais Windows, a abordagem mais confiavel e entrar no container interativamente e colar os comandos.

1. Acesse o terminal do pod kafka-client:
   ```kubectl exec -it kafka-client -- /bin/bash```

2. Dentro do pod, copie e cole os comandos abaixo para limpar (caso existam) e criar os topicos necessarios com fator de replicacao 1:

```
# Deletar topicos existentes (limpeza)
kafka-topics --bootstrap-server local-confluent-kafka-cp-kafka-headless:9092 --topic payment-request --delete --if-exists
kafka-topics --bootstrap-server local-confluent-kafka-cp-kafka-headless:9092 --topic payment-response --delete --if-exists
kafka-topics --bootstrap-server local-confluent-kafka-cp-kafka-headless:9092 --topic restaurant-approval-request --delete --if-exists
kafka-topics --bootstrap-server local-confluent-kafka-cp-kafka-headless:9092 --topic restaurant-approval-response --delete --if-exists
kafka-topics --bootstrap-server local-confluent-kafka-cp-kafka-headless:9092 --topic customer --delete --if-exists

# Criar os topicos novos
kafka-topics --bootstrap-server local-confluent-kafka-cp-kafka-headless:9092 --topic customer --create --partitions 3 --replication-factor 1 --if-not-exists
kafka-topics --bootstrap-server local-confluent-kafka-cp-kafka-headless:9092 --topic payment-request --create --partitions 3 --replication-factor 1 --if-not-exists
kafka-topics --bootstrap-server local-confluent-kafka-cp-kafka-headless:9092 --topic payment-response --create --partitions 3 --replication-factor 1 --if-not-exists
kafka-topics --bootstrap-server local-confluent-kafka-cp-kafka-headless:9092 --topic restaurant-approval-request --create --partitions 3 --replication-factor 1 --if-not-exists
kafka-topics --bootstrap-server local-confluent-kafka-cp-kafka-headless:9092 --topic restaurant-approval-response --create --partitions 3 --replication-factor 1 --if-not-exists
```
3. Digite exit para sair do pod e voltar ao seu terminal local.

### 6. Subir os Microsservicos
Agora que a infraestrutura base (Kafka + Topicos + Banco) esta 100% pronta e configurada, suba todos os deployments da aplicacao (Order, Payment, Restaurant e Customer):
```kubectl apply -f application-deployment-local.yml```

---

## Como Limpar o Ambiente (Reset)

Se precisar destruir o ambiente para comecar do zero (ex: erros de conexao por arquivos antigos presos em cache/disco), execute:

### 1. Desinstalar o Kafka
```
helm uninstall local-confluent-kafka
```

### 2. Deletar os Deployments da aplicacao e infraestrutura
```
kubectl delete -f application-deployment-local.yml
kubectl delete -f postgres-deployment.yml
kubectl delete -f kafka-client.yml
```

### 3. Limpar os volumes persistentes (CRITICO: apaga dados antigos do Kafka e Postgres)
```kubectl delete pvc --all```

Apos executar os comandos de limpeza, voce pode iniciar o Passo a Passo novamente.