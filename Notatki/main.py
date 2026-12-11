class Notatka:

    licznik = 0

    def __init__(self, tytul, tresc):
        Notatka.licznik += 1
        self.__id = Notatka.licznik
        self._tytul = tytul
        self._tresc = tresc

    def wyswietl(self):
        print(f'Tytuł {self._tytul}, tresc: {self._tresc}')

    def diagnozuj(self):
        print(f'{Notatka.licznik}; {self.__id}; {self._tytul}; {self._tresc}')

if __name__ == '__main__':
    notatka1 = Notatka('Zakupy', 'Kupić chleb')
    notatka1.wyswietl()
    notatka1.diagnozuj()
    notatka2 = Notatka('Sen', 'Wyspać się')
    notatka2.wyswietl()
    notatka2.diagnozuj()
