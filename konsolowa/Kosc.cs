using System;

namespace Konsolowa
{
    public class Kosc
    {
        public static int liczbaInstancji = 0;
        
        public string[] obrazy = { "kosc0.png", "kosc1.png", "kosc2.png", "kosc3.png", "kosc4.png", "kosc5.png", "kosc6.png" };
        public int liczbaOczek;
        public int idObrazu;
        public bool czyDostepna;

        public Kosc()
        {
            Random rand = new Random();
            this.liczbaOczek = rand.Next(1, 7);
            this.idObrazu = this.liczbaOczek;
            this.czyDostepna = true;
            liczbaInstancji++;
        }

        public Kosc(int wartosc)
        {
            if (wartosc >= 1 && wartosc <= 6)
            {
                this.liczbaOczek = wartosc;
            }
            else
            {
                this.liczbaOczek = 0;
            }
            this.idObrazu = this.liczbaOczek;
            this.czyDostepna = true;
            liczbaInstancji++;
        }

        public void Rzut()
        {
            if (this.czyDostepna)
            {
                Random rand = new Random();
                this.liczbaOczek = rand.Next(1, 7);
                this.idObrazu = this.liczbaOczek;
            }
        }

        public void Blokuj()
        {
            this.czyDostepna = false;
        }

        public string WartoscSlownie()
        {
            string[] slownik = { "zero", "jeden", "dwa", "trzy", "cztery", "piec", "szesc" };
            if (this.liczbaOczek >= 0 && this.liczbaOczek <= 6)
            {
                return slownik[this.liczbaOczek];
            }
            return "nieznana";
        }
    }
}
