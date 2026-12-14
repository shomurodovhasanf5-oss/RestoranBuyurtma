# Restoran buyurtmalarini boshqarish (Java)

39-topshiriq: Java dasturlash tilida kichik loyiha.

## Vazifalar
- `Food`, `Customer`, `Order` klasslari
- Menyu yaratish (`Menu` klassi)
- Buyurtma shakllantirish
- Buyurtmaga bir nechta taom qo'shish
- Chegirma va umumiy summani hisoblash

## Chegirma qoidasi
- Doimiy mijozga — 10%
- Buyurtma summasi 200 000 so'mdan oshsa — qo'shimcha 5%

## Fayllar
| Fayl | Vazifasi |
|------|----------|
| `src/Food.java` | Taom: id, nomi, turi, narxi |
| `src/Customer.java` | Mijoz: ismi, telefoni, doimiy mijozmi |
| `src/Menu.java` | Menyu: taom qo'shish, raqami bo'yicha topish, chiqarish |
| `src/Order.java` | Buyurtma: taom qo'shish, summa, chegirma, jami, chek |
| `src/Main.java` | Dasturni ishga tushirish (namuna buyurtmalar) |

## Ishga tushirish (Java 22+)
```
java src/Main.java
```
yoki
```
javac -d bin src/*.java
java -cp bin Main
```

## Natija
![Natija](screenshots/Natija.png)
