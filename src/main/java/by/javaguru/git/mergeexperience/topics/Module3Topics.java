package by.javaguru.git.mergeexperience.topics;

public enum Module3Topics {
    HIBERNATE(1, "HIBERNATE", "Введение в HIBERNATE", "non-functional"),
    OBJECTS_IN_HIBERNATE(2, "Objects in HIBERNATE", "Работа с объектами в HIBERNATE", "non-functional"),
    OBJECT_RELATIONAL_MODEL(3, "Object-relational model", "Основы отображения объектно-реляционной модели",
            "non-functional"),
    CLASS_HIERARCHY(4, "Class hierarchy", "Отображение иерархии классов", "non-functional"),
    RELATIONSHIP(5, "Relationships", "Отображение отношений", "non-functional"),
    HQL_JPQL(6, "HQL/JPQL", "Объектно-ориентированный языек запросов", "non-functional"),
    CRITERIA_JPA(7, "CRITERIA JPA", "Запросы CRITERIA JPA", "non-functional"),
    TRANSACTIONS_AND_CONCURRENCY(8, "Transactions and concurrency", "Транзакции и параллелизм",
            "non-functional");

    private int order;
    private String topic;
    private String desc;
    private final String url;

    Module3Topics(int order, String topic, String desc, String url) {
        this.order = order;
        this.topic = topic;
        this.desc = desc;
        this.url = url;
    }

    public int getOrder() {
        return order;
    }

    public String getTopic() {
        return topic;
    }

    public String getDesc() {
        return desc;
    }

    public String getUrl() {
        return url;
    }
}
