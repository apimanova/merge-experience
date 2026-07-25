package by.javaguru.git.mergeexperience.topics;

public enum Module1Topics {
    JAKARTA(1, "Jakarta ", "Обзор java enterprise технологий", "jakarta.html"),
    MAVEN(2, "Apache Maven ", "Изучение сборщика проектов Maven", "non-functional"),
    TOMCAT(3, "Apache Tomcat ", "Изучение основ HTTP, TCP/IP и web сервера Tomcat", "non-functional"),
    SERVLET(4, "HttpServlet ", "Освоение технологии java сервлетов", "non-functional"),
    GIT(5, "GIT ", "Работа с системой контроля версий GIT", "non-functional");

    private int order;
    private String topic;
    private String desc;
    private final String url;

    Module1Topics(int order, String topic, String desc, String url) {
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
