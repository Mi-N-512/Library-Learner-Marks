
public class Learner {
    
    //question 2.1
    private String fullname;
    private double term1 , term2 , term3 ;
    
    //q2.2

    public Learner(String n, double t1, double t2, double t3) {
        this.fullname = n;
        this.term1 = t1;
        this.term2 = t2;
        this.term3 = t3;
    }
    
    //q2.3

    public String getFullname() {
        return fullname.substring(0,fullname.indexOf(" "));
    }

//q2.4
   
    public String getSurname()
    {
        return fullname.substring(fullname.indexOf(" ") + 1);
    }
    
    //q2.5

    @Override
    public String toString() {
        return "Learner{" + "fullname=" + fullname + ", term1=" + term1 + ", term2=" + term2 + ", term3=" + term3 + '}';
    }
    
    //q2.6
    public double getavg ()
    {
        double avg = (term1 + term2 + term3/3);
        return Math.round((avg*10))/10;
    }
    
    //q2.7
    public double gethighestmark()
    {
                if (term1 > term2 && term1 > term3) {
                    return term1;
                    
                } else if (term2 > term1 && term2 > term3) {
                    return term2;
                    
                } else if (term3 > term1 && term3 > term2) {
                    return term3;
}
                
//q2.8

/*public String gethighestterm()
{
       if (term1 > term2 && term1 > term3) {
                    return "term1";
                    
                } else if (term2 > term1 && term2 > term3) {
                    return "term2";
                    
                } else if (term3 > term1 && term3 > term2) {
                    return "term3";
}
} */  




        return Math.max(term1, Math.max(term2, term3));
    } // gethighestmark
} // Learner
