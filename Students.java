import java.util.ArrayList;

public class Students{
    public String name;
    public ArrayList<Double> marks;

    public Students(String name,ArrayList<Double> matks){
        this.name=name;
        this.marks=matks;
    }

    public double avg(){
        double sum=0;
        if(this.marks.isEmpty()){
            System.out.println("No marks added!");
            return 0;
        }
        for(Double a:this.marks){
            sum+=a;
        }
        return sum/this.marks.size();
    }
    public double high(){
        if(this.marks.isEmpty()){
            System.out.println("No marks added!");
            return 0;
        }
        double h=this.marks.get(0);
        for(double a:this.marks){
            if(h<=a)h=a;
        }
        return h;
    }
    
    public double low(){
        if(this.marks.isEmpty()){
            System.out.println("No marks added!");
            return 0;
        }
        double h=this.marks.get(0);
        for(double a:this.marks){
            if(h>=a)h=a;
        }
        return h;
    }
    public String toString(){
        return ("Name:"+this.name+"\nAverage Score:"+this.avg()+"\nHighest Score:"+this.high()+"\nLowest Score:"+this.low());
    }
}