# Gợi ý phần xử lý

Mỗi đoạn dưới đây viết vào **ngay dưới** dòng khai báo `kq = null` trong file tương ứng. Khi tập làm, thử tự viết trước rồi mới mở gợi ý. Các ví dụ dùng mã câu hỏi cài sẵn trong từng file.

## TCP

### [BaiTCP.java](src/TCP/BaiTCP.java)

a.edu, b.io, c.edu → a.edu, c.edu

```java
StringJoiner ds = new StringJoiner(", ");
for (String ten : data.split(",")) {
    ten = ten.trim();
    if (ten.endsWith(".edu")) ds.add(ten);
}
kq = ds.toString();
```

### [Data.java](src/TCP/Data.java)

7, 5 → [12, 35]

```java
kq = new int[]{a + b, a * b};
```

### [DataChuoi.java](src/TCP/DataChuoi.java)

AbZ!, 3 → DeC!

```java
StringBuilder chuoi = new StringBuilder();
for (char c : data.toCharArray()) {
    int dau = c >= 'a' && c <= 'z' ? 'a' : c >= 'A' && c <= 'Z' ? 'A' : -1;
    if (dau != -1) c = (char) (dau + Math.floorMod(c - dau + shift % 26, 26));
    chuoi.append(c);
}
kq = chuoi.toString();
```

### [ByteRaw.java](src/TCP/ByteRaw.java)

1,3,9,19,33,20 → 20,5

```java
String[] a = data.split(",");
int lonNhat = Integer.MIN_VALUE;
int nhi = Integer.MIN_VALUE;
int viTri = -1;
for (String so : a) lonNhat = Math.max(lonNhat, Integer.parseInt(so.trim()));
for (int i = 0; i < a.length; i++) {
    int n = Integer.parseInt(a[i].trim());
    if (n < lonNhat && (viTri == -1 || n > nhi)) {
        nhi = n;
        viTri = i;
    }
}
kq = nhi + "," + viTri;
```

### [DoiTuong.java](src/TCP/DoiTuong.java)

T520 thinkpad lenovo | 1899 → lenovo thinkpad T520 | 9981

```java
List<String> a = Arrays.asList(x.name.trim().split("\\s+"));
Collections.swap(a, 0, a.size() - 1);
x.name = String.join(" ", a);
x.quantity = Integer.parseInt(new StringBuilder("" + x.quantity).reverse().toString());
kq = x;
```

### [Gzip.java](src/TCP/Gzip.java)

123 → 321|MzIx

```java
String dao = new StringBuilder(data).reverse().toString();
kq = dao + "|" + Base64.getEncoder().encodeToString(dao.getBytes(UTF_8));
```

### [Nio.java](src/TCP/Nio.java)

GET /a?b=2 và Host: a.vn → GET;/a?b=2;a.vn

```java
String[] dong = data.split("\r\n");
String[] dau = dong[0].split("\\s+");
String host = "";
for (String d : dong)
    if (d.regionMatches(true, 0, "Host:", 0, 5)) host = d.substring(5).trim();
kq = dau[0] + ";" + dau[1] + ";" + host;
```

## UDP

### [BaiUDP.java](src/UDP/BaiUDP.java)

1,5,3,9,2 → 9,1

```java
int max = Integer.MIN_VALUE;
int min = Integer.MAX_VALUE;
for (String so : data.split(",")) {
    int n = Integer.parseInt(so.trim());
    max = Math.max(max, n);
    min = Math.min(min, n);
}
kq = max + "," + min;
```

### [Chuoi.java](src/UDP/Chuoi.java)

nGUYEN   vAN a → Nguyen Van A

```java
StringJoiner ds = new StringJoiner(" ");
for (String tu : data.toLowerCase(Locale.ROOT).trim().split("\\s+"))
    if (!tu.isEmpty()) ds.add(Character.toUpperCase(tu.charAt(0)) + tu.substring(1));
kq = ds.toString();
```

### [DoiTuong.java](src/UDP/DoiTuong.java)

nguyen van tuan nam → Nguyen Van Tuan Nam | namnvt@ptit.edu.vn

```java
String[] a = x.name.toLowerCase(Locale.ROOT).trim().split("\\s+");
StringBuilder mail = new StringBuilder(a[a.length - 1]);
for (int i = 0; i < a.length; i++) {
    if (i < a.length - 1) mail.append(a[i].charAt(0));
    a[i] = Character.toUpperCase(a[i].charAt(0)) + a[i].substring(1);
}
x.name = String.join(" ", a);
x.email = mail + "@ptit.edu.vn";
kq = x;
```

## RMI

### [BaiRMI.java](src/RMI/BaiRMI.java)

Hello World! → Hello%20World!

```java
kq = new URI(null, null, data, null).toASCIIString();
```

### [MangByte.java](src/RMI/MangByte.java)

[1,2,3,2,1] → [3,1]

```java
int[] dem = new int[256];
for (byte x : a) dem[x & 255]++;
byte min = a[0];
for (byte x : a) if (dem[x & 255] < dem[min & 255]) min = x;
kq = new byte[]{min, (byte) dem[min & 255]};
```

### [Data.java](src/RMI/Data.java)

[3,8,5,10,7] → [2,4]

```java
kq = new ArrayList<>();
for (int i = 0; i < a.length; i++)
    if ((i == 0 || a[i] > a[i - 1]) && (i == a.length - 1 || a[i] > a[i + 1]))
        kq.add(i + 1);
```

### [DoiTuong.java](src/RMI/DoiTuong.java)

HIGH, 10 → true | ESCALATE_L1

```java
String p = x.getPriority();
int h = x.getOpenedHoursAgo();
int muc = Map.of("CRITICAL", 2, "HIGH", 8, "MEDIUM", 24, "LOW", 72).get(p);
x.setBreached(h > muc);
boolean cap2 = p.equals("CRITICAL") || h > 96;
x.setAction(!x.isBreached() ? "MONITOR" : cap2 ? "ESCALATE_L2" : "ESCALATE_L1");
kq = x;
```

## WS

### [BaiWS.java](src/WS/BaiWS.java)

HelloWorld → dlroWolleH

```java
kq = new StringBuilder(data).reverse().toString();
```

### [KyTu.java](src/WS/KyTu.java)

[97,98,99,100] → [100,97,98,99]

```java
if (!a.isEmpty()) Collections.rotate(a, a.get(0));
kq = a;
```

### [Data.java](src/WS/Data.java)

[3,30,34,5,9] → 9534330

```java
List<String> chuoi = new ArrayList<>();
for (int x : a) chuoi.add(String.valueOf(x));
chuoi.sort((x, y) -> (y + x).compareTo(x + y));
kq = String.join("", chuoi);
```

### [SoapData.java](src/WS/SoapData.java)

[2,5,8] → [EVEN=2, ODD=1]

```java
int chan = 0;
for (int n : a) if (n % 2 == 0) chan++;
kq = List.of("EVEN=" + chan, "ODD=" + (a.size() - chan));
```

### [SoapDoiTuong.java](src/WS/SoapDoiTuong.java)

Giá 1000, thuế 10%, giảm 5% → finalPrice = 1045

```java
float gia = x.getPrice() * (1 + x.getTaxRate()/100f) * (1 - x.getDiscount()/100f);
x.setFinalPrice(gia);
kq = x;
```

### [DoiTuong.java](src/WS/DoiTuong.java)

A 2014, B 2008, C 2008 → B 2008, C 2008, A 2014

```java
a.sort((x, y) -> x.getStartDate().compare(y.getStartDate()));
kq = a;
```

## MIXED

### [BaiMIXED.java](src/MIXED/BaiMIXED.java)

7, 5 → 12

```java
kq = String.valueOf(a + b);
```
