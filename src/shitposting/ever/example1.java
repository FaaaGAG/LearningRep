package shitposting.ever;

import java.io.*;

public class example1 {
    public static void main(String[] args) {
        Worker A = new Worker(1, "Bob", "Cleaner");
        Worker B = new Worker(2, "Alice", "Whore");
        ReadWorkerInformation rwi = new ReadWorkerInformation("3.txt");
        System.out.println(rwi.toString());
        System.out.println(rwi.createWorker().toString());
    }
}

class ReadWorkerInformation {
    private String line;
    private int id;
    private String name;
    private String job;

    public Worker createWorker(){
        return new Worker(id, name, job);
    }
    public ReadWorkerInformation(String fileName){
        File file = new File("src/shitposting/ever/resource/"+fileName);
        try {
            FileReader fileReader = new FileReader(file);
            BufferedReader bufferedReader = new BufferedReader(fileReader);
            line = bufferedReader.readLine();
            String[] str;
            String temp;
            str = line.split(";");
            for(int i = 0; i<str.length; i++){
                temp = str[i].replaceAll("\\w+:", "");
                System.out.print(temp+"\n");
                switch (str[i].replaceAll(":\\w+", "")){
                    case  "ID":
                        this.id = Integer.parseInt(temp);
                        break;
                    case "NAME":
                        this.name = temp;
                        break;
                    case "JOB":
                        this.job = temp;
                        break;
                }
            }

            bufferedReader.close();
            fileReader.close();
        } catch (FileNotFoundException e) {
            System.out.println("File not found");
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public String toString() {
        return "ID: " + id + ", Имя: " + name + ", Должность: "  + job + ".";
    }
}
class Worker implements Employee {
    private int id;
    private String name;
    private String job;

    public int getId() {
        return id;
    }
    public Worker(int id, String name, String job) {
        this.id = id;
        this.name = name;
        this.job = job;
        createJobApplication();
        doWork();
    }

    @Override
    public void doWork() {
        System.out.println("work is done");
    }

    @Override
    public void createJobApplication() {
        String url = "src/shitposting/ever/resource/"+id+".txt";
        File file = new File(url);
        try {
            PrintWriter fileWriter = new PrintWriter(file);
            fileWriter.write("ID:"+ id+ ";");
            fileWriter.write("NAME:"+name+";");
            fileWriter.write("JOB:"+job+";");
            fileWriter.close();
        } catch (IOException e) {
            System.out.println("File cant be created");
            throw new RuntimeException(e);
        }
    }

    @Override
    public String toString() {
        return "ID: " + id + ", ИМЯ: "+ name + ", ДОЛЖНОСТЬ: " + job;
    }
}

interface Employee{
    void doWork(); //здесь должен описываться рабочий функционал
    void createJobApplication(); //создать текстовый файл с данными о работнике
}