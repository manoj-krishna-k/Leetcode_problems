class Solution {
    public int compareVersion(String version1, String version2) {
        String[] ver1=version1.split("\\.");
        String[] ver2=version2.split("\\.");
        int num1=0;
        int num2=0;
        int size=Math.max(ver1.length,ver2.length);
        for(int i=0;i<size;i++){
            if(i<ver1.length)num1=Integer.parseInt(ver1[i]);
            if(i<ver2.length)num2=Integer.parseInt(ver2[i]);
            //System.out.println(num1+" "+num2);
            if(num1>num2)return 1;
            if(num2>num1)return -1;
            num1=0;
            num2=0;

        }
        return 0;
    }}