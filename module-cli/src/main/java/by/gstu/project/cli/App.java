package by.gstu.project.cli;

import by.gstu.project.core.LogicService;

public class App {
    public static void main(String[] args) {
        LogicService service = new LogicService();
        System.out.println(service.getMessage());
    }
}