public class SeatRequest {
    int customerId; //müşteri kimlik numarası
    String movieName;//izlenen film
    long requestTime;// film için istek yapılan saat
    public SeatRequest(int customerId,String movieName,long requestTime){//constructor
        this.customerId=customerId;
        this.requestTime=requestTime;
        this.movieName=movieName;
    }
    public void displayRequest(){//müşteri bilgileri bastırır
        System.out.println("customerId:"+customerId);
        System.out.println("movie Name :"+ movieName);
        System.out.println("request time :"+requestTime);
        System.out.println("==============");

    }
}
