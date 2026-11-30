import java.util.Scanner;

public class TaskManager {
    public static void main(String[] args) {
        try(Scanner scanner = new Scanner(System.in)){

            String[] tasks = new String[100];
            boolean[] completedTasks = new boolean[100];

            int taskCount = 0;
            int choice;

            do{
                System.out.println("\n------------ TASK MANAGER ------------");
                System.out.println("1. Создать задачу");
                System.out.println("2. Посмотреть список задач");
                System.out.println("3. Выполнить задачу");
                System.out.println("4. Удалить задачу");
                System.out.println("5. Посмотреть кол-во задач");
                System.out.println("6. Выход");

                System.out.print("Выберите действие: ");
                choice = Integer.parseInt(scanner.nextLine());

                switch (choice){
                    case 1 -> {
                        if (taskCount >= tasks.length){
                            System.out.println("Очередь задач заполнена!");
                            continue;
                        }

                        System.out.print("Введите название задачи: ");
                        String taskName = scanner.nextLine();

                        tasks[taskCount] = taskName;
                        completedTasks[taskCount] = false;
                        taskCount++;

                        System.out.println("Задача успешно создана!");
                    }
                    case 2 -> {
                        if (taskCount == 0){
                            System.out.println("У вас нет задач!");
                            continue;
                        }

                        System.out.println("------------ СПИСОК ЗАДАЧ ------------");

                        for (int i = 0; i < taskCount; i++) {
                            String status = completedTasks[i] ? "Выполнена" : "В работе";

                            System.out.printf("%d. %s [%s]\n", i + 1, tasks[i], status);
                        }
                    }
                    case 3 -> {
                        System.out.print("Введите номер задачи, которую хотите выполнить: ");
                        int taskNumber = Integer.parseInt(scanner.nextLine()) - 1;

                        if (taskNumber < 0 || tasks[taskNumber] == null || completedTasks[taskNumber]){
                            System.out.println("Данную задачу невозможно выполнить.");
                            System.out.println("Ее не существует, либо она уже выполнена.");
                            continue;
                        }

                        completedTasks[taskNumber] = true;
                        System.out.println("Задача успешно выполнена!");
                    }
                    case 4 -> {
                        System.out.print("Введите номер задачи, которую хотите удалить: ");
                        int taskNumber = Integer.parseInt(scanner.nextLine()) - 1;

                        if (taskNumber < 0 || tasks[taskNumber] == null){
                            System.out.println("Такая задача не существует.");
                            continue;
                        }

                        for (int i = taskNumber; i < taskCount - 1; i++) {
                            tasks[i] = tasks[i + 1];
                            completedTasks[i] = completedTasks[i + 1];
                        }

                        taskCount--;
                        System.out.println("Задача успешно удалена!");
                    }
                    case 5 -> System.out.println("Общее кол-во задач: " + taskCount);
                    case 6 -> System.out.println("Завершение работы.");
                }
            }while(choice != 6);
        }
    }
}
