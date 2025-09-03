public class PrisonerTest {
        public static void main(String[] args){
            Prisoner Bryan = new Prisoner();
            Prisoner ell = new Prisoner();
    
            Bryan.name = "Tim";
            Bryan.height = 1.73;
            Bryan.sentence = 6;
            
            ell.name = "Tom";
            ell.height = 1.71; 
            ell.sentence = 4;
            System.out.println("====================================");

            System.out.println("Tim == Tom ? " + (ell == Bryan)); // diharapkan false

            System.out.println("====================================");
            System.out.println("nama: " +Bryan.name);
            System.out.println("tinggi: "+Bryan.height+" m");
            System.out.println("selama: "+Bryan.sentence+" tahun");
            System.out.println("====================================");
            System.out.println("nama: " +ell.name);
            System.out.println("tinggi: "+ell.height+" m");
            System.out.println("selama: "+ell.sentence+" tahun");
            System.out.println("====================================");
            System.out.println("Alamat-ish Tim: " + ell); // menampilkan class@hashCode
            System.out.println("Alamat-ish Tom: " + Bryan);
            System.out.println("====================================");


            // CAMERA
            camera button1 = new camera(); 
            camera button2 = new camera();
            camera button3 = new camera();
            button1.play();
            button2.play2();
            button3.play3();
            System.out.println("====================================");
            camera button4 = new camera();
            camera button5 = new camera();
            button4.stop();
            button5.menu();
            // TV   
            System.out.println("====================================");
            camera button7 = new camera();
            camera button8 = new camera();
            camera button9 = new camera();
            button7.playtv();
            button8.menutv();
            button9.stoptv();
            System.out.println("====================================");
       }
}



