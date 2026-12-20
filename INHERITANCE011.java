import java.util.ArrayList;
import java.util.Scanner ;
abstract class Asset{
    private String name ;
    private double value ;
    private int acquisitionDate ;

    public Asset(String name, double value, int acquisitionDate) {
        this.name=name ;
        this.value=value ;
        this.acquisitionDate=acquisitionDate ;
    }

    public String getName() {
        return name ;
    }

    public double getValue() {
        return value ;
    }

    public int getAcquis() {
        return acquisitionDate ;
    }
    
    public abstract double getDepreciation() ;
}

class FixedAsset extends Asset{
    private double usefullife ;
    public FixedAsset(String name,double value, double usefullife) {
        super(name,value,0) ;
        this.usefullife=usefullife ;
    }

    public double getDepreciation() {
        return super.getValue() /this.usefullife ;
    }

}


class CurrentAsset extends Asset{
    private double liquidationValue ;
    public CurrentAsset(String name, double value, double liquidationValue) {
        super(name,value,0) ;
        this.liquidationValue=liquidationValue ;
    }
    public double getDepreciation() {
        return super.getValue()*0.1 ;
    }
}
class IntangibleAsset extends Asset{
    private double amortizationPeriod ;
    public IntangibleAsset(String name, double value, double amortizationPeriod) {
        super(name,value,0) ;
        this.amortizationPeriod=amortizationPeriod ;
    }
    public double getDepreciation() {
        return super.getValue() / amortizationPeriod ;

    }
}

class AssetManager {
    ArrayList<Asset> assets ;
    public AssetManager() {
        assets=new ArrayList<>() ;
    }
    public void addAsset(Asset a) {
        assets.add(a) ;

    }
    public double getTotalValue() {
        double total=0 ;
        for(Asset x:assets) {
            total+=x.getValue() ;
        }
        return total ;
    }

    public double getTotalDepreciation() {
        double total=0 ;
        for(Asset x:assets) {
            total+=x.getDepreciation() ;
        }
        return total ;
    }
    public String displayInFo() {
        String ans="" ;
        for(Asset x: assets) {
            ans=ans+String.format("Asset Name: %s\n",x.getName())+
                String.format("Asset Value: %.1f\n",x.getValue())+
                String.format("Depreciation: %.1f\n",x.getDepreciation())+
                String.format("---------------------------\n") ;
        }
        return ans ;
    }
    public String displayTotal() {
        return String.format("Total Value of Assets: %.1f\n",this.getTotalValue())+
               String.format("Total Depreciation of Assets: %.1f",this.getTotalDepreciation()) ;

    }
}
public class INHERITANCE011{
    public static void main (String[] args) {
        Scanner sc=new Scanner(System.in) ;
        int t=sc.nextInt() ;
        sc.nextLine() ;
        AssetManager a=new AssetManager() ;
        while(t-->0) {
            String AssetType=sc.next() ;
            String NameAsset=sc.next() ;
            double Value=sc.nextDouble() ;
            if(AssetType.equals("FixedAsset")) {
                double usefulLife=sc.nextDouble() ;
                FixedAsset f=new FixedAsset(NameAsset,Value,usefulLife) ;
                a.addAsset(f);
                sc.nextLine() ;
            }
            else if(AssetType.equals("CurrentAsset")) {
                double liquidationValue=sc.nextDouble() ;
                CurrentAsset c=new CurrentAsset(NameAsset, Value, liquidationValue) ;
                a.addAsset(c);
                sc.nextLine() ;
            }
            else if(AssetType.equals("IntangibleAsset")) {
                double amortizationPeriod=sc.nextDouble() ;
                IntangibleAsset i=new IntangibleAsset(NameAsset, Value, amortizationPeriod) ;
                a.addAsset(i);
                sc.nextLine() ;
            }
        }
        System.out.print(a.displayInFo()) ;
        System.out.println(a.displayTotal()) ;
    }
}