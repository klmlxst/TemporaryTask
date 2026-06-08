using Microsoft.VisualStudio.TestTools.UnitTesting;
using Konsolowa;

namespace Testy
{
    [TestClass]
    public class TestKosc
    {
        [TestMethod]
        public void CzyWartoscWZakresie()
        {
            Kosc kosc = new Kosc();
            kosc.Rzut();
            Assert.IsTrue(kosc.liczbaOczek >= 1 && kosc.liczbaOczek <= 6);
        }

        [TestMethod]
        public void CzyWartoscBezZmianGdyNiedostepna()
        {
            Kosc kosc = new Kosc(3);
            kosc.Blokuj();
            kosc.Rzut();
            Assert.AreEqual(3, kosc.liczbaOczek);
        }
    }
}
