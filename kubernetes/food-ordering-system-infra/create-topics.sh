kafka-topics --bootstrap-server local-confluent-kafka-cp-kafka-headless:9092 --topic payment-request --delete --if-exists
kafka-topics --bootstrap-server local-confluent-kafka-cp-kafka-headless:9092 --topic payment-response --delete --if-exists
kafka-topics --bootstrap-server local-confluent-kafka-cp-kafka-headless:9092 --topic restaurant-approval-request --delete --if-exists
kafka-topics --bootstrap-server local-confluent-kafka-cp-kafka-headless:9092 --topic restaurant-approval-response --delete --if-exists
kafka-topics --bootstrap-server local-confluent-kafka-cp-kafka-headless:9092 --topic customer --delete --if-exists

kafka-topics --bootstrap-server local-confluent-kafka-cp-kafka-headless:9092 --topic customer --create --partitions 3 --replication-factor 1 --if-not-exists
kafka-topics --bootstrap-server local-confluent-kafka-cp-kafka-headless:9092 --topic payment-request --create --partitions 3 --replication-factor 1 --if-not-exists
kafka-topics --bootstrap-server local-confluent-kafka-cp-kafka-headless:9092 --topic payment-response --create --partitions 3 --replication-factor 1 --if-not-exists
kafka-topics --bootstrap-server local-confluent-kafka-cp-kafka-headless:9092 --topic restaurant-approval-request --create --partitions 3 --replication-factor 1 --if-not-exists
kafka-topics --bootstrap-server local-confluent-kafka-cp-kafka-headless:9092 --topic restaurant-approval-response --create --partitions 3 --replication-factor 1 --if-not-exists