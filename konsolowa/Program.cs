using System;

namespace Konsolowa
{
    class Program
    {
        static void Main(string[] args)
        {
            Console.WriteLine("Utworzenie pierwszej kosci (losowej):");
            Kosc kosc1 = new Kosc();
            Console.WriteLine($"Liczba instancji: {Kosc.liczbaInstancji}");
            Console.WriteLine($"Liczba oczek: {kosc1.liczbaOczek} ({kosc1.WartoscSlownie()})");
            Console.WriteLine($"Nazwa pliku: {kosc1.obrazy[kosc1.idObrazu]}");

            Console.WriteLine("\nUtworzenie drugiej kosci:");
            Console.Write("Podaj wartosc poczatkowa dla kosci: ");
            string input = Console.ReadLine();
            int wartosc;
            if (!int.TryParse(input, out wartosc))
            {
                wartosc = 0;
            }

            Kosc kosc2 = new Kosc(wartosc);
            Console.WriteLine($"Liczba instancji: {Kosc.liczbaInstancji}");
            Console.WriteLine($"Liczba oczek: {kosc2.liczbaOczek} ({kosc2.WartoscSlownie()})");
            Console.WriteLine($"Nazwa pliku: {kosc2.obrazy[kosc2.idObrazu]}");
        }
    }
}
