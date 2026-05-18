public class Static {
    public static void main(String[] args) {
        School s1 = new School();
        School s2 = new School();
        //note you can assign value using class if the variable is static 
        School.SchoolName  = "kc";
        s1.name = "Aniket";
        s1.SchoolName = "DAV";
        //here we can see that giving schoolNAme to s1 will 
        //also give schoolName to s2  as schoolName is static
        System.out.println(s1.getName()+" and "+ s1.getSchoolName());
        System.out.println(s2.getName()+" and "+ s2.getSchoolName());
        System.out.println(School.SchoolName);

    }
}

class School{
    String name;
    static String SchoolName;

    void setName(String name,String SchoolName){
        this.name = name;
        this.SchoolName = SchoolName;
    }
    String getName(){
        return name;
    }
    String getSchoolName(){
        return SchoolName;
    }
}