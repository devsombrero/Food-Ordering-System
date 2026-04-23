# Food Ordering System - Local Infrastructure Setup

This repository contains the infrastructure and local configuration based on Kubernetes to run the Food Ordering System. The environment uses Helm for Confluent Kafka, and YAML manifest files to provision PostgreSQL, the Kafka client, and the microservices.

## Prerequisites

Make sure you have the following tools installed and configured on your machine:
- [Docker Desktop](https://www.docker.com/products/docker-desktop/) (or Minikube/Kind) with Kubernetes enabled.
- [kubectl](https://kubernetes.io/docs/tasks/tools/) configured for your local cluster.
- [Helm](https://helm.sh/docs/intro/install/) installed.
- Git.

---

## Step-by-Step to Set Up the Environment

Follow the steps below in order to ensure that the infrastructure comes up correctly before the applications try to connect.

### 1. Clone the Confluent Kafka Chart
First, clone the official Confluent Helm charts repository:
git clone https://github.com/confluentinc/cp-helm-charts

### 2. Install Kafka via Helm
Access the cloned directory or point directly to the folder at installation time. To install version 0.6.0 of Kafka on your local cluster, run:
helm install local-confluent-kafka ./cp-helm-charts --version 0.6.0

> Note: Wait a few minutes until all Zookeeper and Kafka pods are in Running and Ready status. Check with kubectl get pods -w.

### 3. Database (PostgreSQL)
Bring up the PostgreSQL deployment and service:
kubectl apply -f postgres-deployment.yml

### 4. Kafka Client (For topic creation)
Bring up the client pod that we will use to manage Kafka topics:
kubectl apply -f kafka-client.yml

### 5. Create the Kafka Topics
Since the kubectl cp command can be unstable with .sh files in some Windows terminals, the most reliable approach is to enter the container interactively and paste the commands.

1. Access the kafka-client pod terminal:
   ```kubectl exec -it kafka-client -- /bin/bash```

2. Inside the pod, copy and paste the commands below to clean up (if they exist) and create the necessary topics with replication factor 1:

```
# Delete existing topics (cleanup)
kafka-topics --bootstrap-server local-confluent-kafka-cp-kafka-headless:9092 --topic payment-request --delete --if-exists
kafka-topics --bootstrap-server local-confluent-kafka-cp-kafka-headless:9092 --topic payment-response --delete --if-exists
kafka-topics --bootstrap-server local-confluent-kafka-cp-kafka-headless:9092 --topic restaurant-approval-request --delete --if-exists
kafka-topics --bootstrap-server local-confluent-kafka-cp-kafka-headless:9092 --topic restaurant-approval-response --delete --if-exists
kafka-topics --bootstrap-server local-confluent-kafka-cp-kafka-headless:9092 --topic customer --delete --if-exists

# Create the new topics
kafka-topics --bootstrap-server local-confluent-kafka-cp-kafka-headless:9092 --topic customer --create --partitions 3 --replication-factor 1 --if-not-exists
kafka-topics --bootstrap-server local-confluent-kafka-cp-kafka-headless:9092 --topic payment-request --create --partitions 3 --replication-factor 1 --if-not-exists
kafka-topics --bootstrap-server local-confluent-kafka-cp-kafka-headless:9092 --topic payment-response --create --partitions 3 --replication-factor 1 --if-not-exists
kafka-topics --bootstrap-server local-confluent-kafka-cp-kafka-headless:9092 --topic restaurant-approval-request --create --partitions 3 --replication-factor 1 --if-not-exists
kafka-topics --bootstrap-server local-confluent-kafka-cp-kafka-headless:9092 --topic restaurant-approval-response --create --partitions 3 --replication-factor 1 --if-not-exists
```
3. Type exit to exit the pod and return to your local terminal.

### 6. Bring Up the Microservices
Now that the base infrastructure (Kafka + Topics + Database) is 100% ready and configured, bring up all the application deployments (Order, Payment, Restaurant, and Customer):
```kubectl apply -f application-deployment-local.yml```

---

## How to Clean the Environment (Reset)

If you need to destroy the environment to start from scratch (e.g., connection errors due to old files stuck in cache/disk), run:

### 1. Uninstall Kafka
```
helm uninstall local-confluent-kafka
```

### 2. Delete the Application and Infrastructure Deployments
```
kubectl delete -f application-deployment-local.yml
kubectl delete -f postgres-deployment.yml
kubectl delete -f kafka-client.yml
```

### 3. Clean the Persistent Volumes (CRITICAL: deletes old data from Kafka and Postgres)
```kubectl delete pvc --all```

After running the cleanup commands, you can start the Step-by-Step again.