public class Main {
    static void main(String[] args) {
        System.out.println(getBucketCount(3.4,2.1,1.5,2));
    }

public static int getBucketCount(double width, double height, double areaPerBucket, int extraBuckets){

        if(width <= 0 || height <= 0 || areaPerBucket <= 0 || extraBuckets < 0){
            return -1 ;
        }
            double wallSpace = width * height ;
            double totalOfBucket =    Math.ceil(wallSpace / areaPerBucket) - extraBuckets  ;
            return (int) (totalOfBucket);

    }

public static int getBucketCount(double width, double height, double areaPerBucket){
    if(width <= 0 || height <= 0 || areaPerBucket <= 0){
        return -1 ;
    }
    double totalOfBucket = getBucketCount(width,height,areaPerBucket,0);
    return (int) totalOfBucket ;

    }
public static int getBucketCount(double area, double areaPerBucket){
    if(areaPerBucket <= 0 || area <= 0){
        return -1 ;
    }
    double totalBucket = Math.ceil(area /areaPerBucket) ;

    return (int)  totalBucket;

    }
}
