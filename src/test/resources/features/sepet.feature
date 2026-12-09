# language: tr
Özellik: Alışveriş sepeti
  Ziyaretçi ürün detay sayfasından istediği adette ürünü sepete ekleyebilmeli,
  sepetteki tutarı doğru görmeli ve ürünü sepetten çıkarabilmeli.

  Senaryo taslağı: Seçilen adette ürün sepete eklenir ve tutar doğru hesaplanır
    Diyelim ki <id> numaralı ürünün detay sayfasındayım
    Eğer ki ürünü <adet> adet sepete eklersem
    Ve sepete gidersem
    O zaman sepette "<urun>" ürünü görünmeli
    Ve sepetteki adet <adet> olmalı
    Ve sepetteki toplam, ürün fiyatı ile adedin çarpımı olmalı

    Örnekler:
      | id | urun       | adet |
      | 1  | Blue Top   | 1    |
      | 2  | Men Tshirt | 3    |
      | 1  | Blue Top   | 4    |

  Senaryo: Sepetteki ürün silinince sepet boş görünür
    Diyelim ki 2 numaralı ürünün detay sayfasındayım
    Ve ürünü 1 adet sepete eklersem
    Ve sepete gidersem
    Eğer ki sepetteki ürünü silersem
    O zaman sepette hiç ürün kalmamalı
    Ve "Cart is empty!" mesajını görmeliyim
