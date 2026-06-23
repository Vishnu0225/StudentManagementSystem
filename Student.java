public class Student{
    private int id;
    private String name;
    private int age;
    private String branch;

    public Student(int id,String name,int age,String branch){
        this.id = id;
        this.name = name;
        this.age = age;
        this.branch = branch;
    }

    public void setId(int id){
        this.id = id;
    }
    public int getId(){
        return id;
    }
    public void setName(String name){
        this.name = name;
    }
    public String getName(){
        return name;
    }
    public void setAge(int age){
        this.age = age;
    }
    public int getAge(){
        return age;
    }
    public void setBranch(String branch){
        this.branch = branch;
    }
    public String getbranch(){
        return branch;
    }
    @Override
    public String toString(){
        return "ID: "+ id +
               ", Name: "+name +
               ", Age: " +age +
               ", Branch: "+branch;
    }
}
