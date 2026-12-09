# language: tr
Özellik: Ürün arama ve ürün detayı
  Ziyaretçi ürünler sayfasında arama yapabilmeli ve bir ürünün detaylarını görebilmeli.

  Senaryo taslağı: Var olan bir ürün türü arandığında ilgili ürünler listelenir
    Diyelim ki ürünler sayfasındayım
    Eğer ki "<kelime>" kelimesini ararsam
    O zaman "SEARCHED PRODUCTS" başlığını görmeliyim
    Ve en az bir ürün listelenmeli
    Ve listelenen ürünlerden en az birinin adında "<kelime>" geçmeli

    Örnekler:
      | kelime |
      | Top    |
      | Jeans  |
      | Dress  |

  Senaryo: Sitede olmayan bir ürün arandığında hiçbir ürün listelenmez
    Diyelim ki ürünler sayfasındayım
    Eğer ki "bil002-olmayan-urun" kelimesini ararsam
    O zaman "SEARCHED PRODUCTS" başlığını görmeliyim
    Ve hiçbir ürün listelenmemeli

  Senaryo: Ürün detay sayfası ürünün adını ve fiyatını gösterir
    Eğer ki 1 numaralı ürünün detay sayfasını açarsam
    O zaman ürün adı "Blue Top" olmalı
    Ve ürün fiyatı 500 olmalı
