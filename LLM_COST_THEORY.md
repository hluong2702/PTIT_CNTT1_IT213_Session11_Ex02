# Phan tich: Vi sao khong dung double/float cho tinh toan tai chinh

Trong Java, `float` va `double` la kieu dau phay dong nhi phan theo chuan IEEE 754.
Chung toi uu cho toc do va mien gia tri rong, khong toi uu cho bieu dien chinh xac cac
gia tri thap phan dung trong tien te.

Nhieu so thap phan quen thuoc nhu `0.1`, `0.075` hay `0.300` khong co bieu dien huu han
trong he nhi phan. Khi gan `double price = 0.075`, gia tri that trong bo nho chi la mot
gia tri nhi phan gan dung. Sai so nay co the rat nho o tung phep tinh, nhung khi nhan
voi so token lon, cong don theo tung request, tung user, tung phong ban va tung moi
truong, ket qua audit co the lech so voi bang gia tai chinh.

Vi du don gian: `0.1 + 0.2` trong `double` thuong khong bang chinh xac `0.3`. Nguyen nhan
khong phai Java tinh sai, ma la do cac so do khong duoc bieu dien chinh xac trong co so 2.
Voi chi phi LLM, gia input `$0.075 / 1,000,000 tokens` va output `$0.300 / 1,000,000 tokens`
la so thap phan can tinh theo quy tac tai chinh, nen viec dua chung vao `double` se dua
sai so bieu dien vao ngay tu dau pipeline.

`BigDecimal` giai quyet bai toan nay bang cach bieu dien so thap phan theo gia tri va
scale ro rang. Khi tao `BigDecimal` tu chuoi, vi du `new BigDecimal("0.075")`, Java giu
dung gia tri thap phan da khai bao. Ket hop voi `RoundingMode.HALF_UP`, moi phep chia va
dinh dang deu co quy tac lam tron xac dinh, phu hop voi yeu cau ghi log, doi soat va
kiem toan chi phi.

Nguyen tac thuc hanh cho bai toan tai chinh:

- Khong tao `BigDecimal` tu literal `double`, vi sai so da ton tai truoc khi vao `BigDecimal`.
- Tao `BigDecimal` tu `String` hoac `BigDecimal.valueOf(long)`.
- Khai bao scale va `RoundingMode` ro rang cho phep chia.
- Format log audit voi scale co dinh, o bai nay la 8 chu so sau dau thap phan.
