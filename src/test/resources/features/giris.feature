# language: tr
Özellik: Kullanıcı girişi ve kaydı
  Kayıtlı bir kullanıcı doğru bilgilerle sisteme girebilmeli ve çıkabilmeli,
  hatalı bilgilerle girişte ya da kayıtlı bir e-postayla yeniden kayıtta uyarı görmeli.

  Geçmiş:
    Diyelim ki giriş sayfasındayım

  Senaryo: Kayıtlı kullanıcı doğru bilgilerle giriş yapar
    Eğer ki test kullanıcısının bilgileriyle giriş yaparsam
    O zaman üst menüde test kullanıcısının adıyla giriş yapıldığını görmeliyim

  Senaryo: Kayıtlı kullanıcı yanlış şifreyle giriş yapamaz
    Eğer ki test kullanıcısının e-postası ve "YanlisSifre99" şifresiyle giriş yaparsam
    O zaman "Your email or password is incorrect!" giriş hata mesajını görmeliyim
    Ve giriş yapılmamış olmalı

  Senaryo taslağı: Sistemde olmayan bilgilerle giriş reddedilir
    Eğer ki "<eposta>" e-postası ve "<sifre>" şifresiyle giriş yaparsam
    O zaman "Your email or password is incorrect!" giriş hata mesajını görmeliyim
    Ve giriş yapılmamış olmalı

    Örnekler:
      | eposta                        | sifre       |
      | kayitsiz.kisi@example.com     | Sifre12345  |
      | bil002.yok.boyle@example.com  | 123456      |
      | baska.ogrenci@example.org     | abc         |

  Senaryo: Giriş yapmış kullanıcı çıkış yapar
    Diyelim ki test kullanıcısıyla giriş yapmışım
    Eğer ki çıkış yaparsam
    O zaman giriş sayfasına geri dönmeliyim
    Ve giriş yapılmamış olmalı

  Senaryo: Kayıtlı e-postayla yeniden kayıt olunamaz
    Eğer ki "Yeni Kisi" adı ve test kullanıcısının e-postasıyla kayıt olmaya çalışırsam
    O zaman "Email Address already exist!" kayıt hata mesajını görmeliyim
