class Hillstations{
    void location(){
System.out.println("Location is:");
}
void famousfor(){
System.out.println("Famous for:");
}
}
class Manali extends Hillstations{
    void location(){
    System.out.println("Manali is in himachal Pradesh");
    }
    void famousfor(){
        System.out.println("It is famous for Hadimba temple and adventourous sports");
    }
}
class Mussourie extends Hillstations{
    void location(){
    System.out.println("Mussourie is in Uttarakhand");
    }
    void famousfor(){
        System.out.println("It is famous for education institutes");
    }
}
class Gulmarg extends Hillstations{
    void location(){
    System.out.println("Gulmarg is in Jammu and Kashmir");
    }
    void famousfor(){
        System.out.println("It is famous for Hadimba temple and adventourous sports");
    }
}
class main {
    public static void main(String[] args) {
        Hillstations A=new Hillstations();
        Hillstations M=new Manali();
        Hillstations Mu=new Mussourie();
        Hillstations G=new Gulmarg();
        A.location();
        A.famousfor();
        M.location();
        M.famousfor();
        Mu.location();
        Mu.famousfor();
        G.location();
        G.famousfor();
    }
}
