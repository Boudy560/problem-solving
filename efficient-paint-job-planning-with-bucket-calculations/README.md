# efficient-paint-job-planning-with-bucket-calculations
**Efficient Paint Job Planning With Bucket Calculations**

Bob is a wall painter and he needs your help. You have to write a program that helps Bob calculate how many buckets of paint he needs to buy before going to work. Bob might also have some extra buckets at home. He also knows the area that he can cover with one bucket of paint.



**1.&#x20;**&#x57;rite a method named **getBucketCount&#x20;**&#x77;ith 4 parameters. The f**irst&#x20;**&#x70;arameter should be named **width** of type **double.** This parameter represents the **width** of the wall.



The **second** parameter should be named **height** of type **double.** This parameter represents the **height** of the wall.



The **third** parameter should be named **areaPerBucket.&#x20;**&#x54;his parameter represents the area that can be covered with one bucket of paint.



The **fourth** parameter should be named **extraBuckets.&#x20;**&#x54;his parameter represents the bucket count that Bob has at home.



The method needs to return a value of type **int&#x20;**&#x74;hat represents the number of buckets that Bob needs to buy before going to work. To calculate the bucket count, refer to the notes below.



If one of the parameters **width, height or areaPerBucket** **is less or equal to 0** **or if extraBuckets** is **less than 0,&#x20;**&#x74;he method needs to **return -1** to indicate an invalid value.



If all parameters are valid, the method needs to calculate the number of buckets and **return** it.



**Examples of input/output:&#xA0;**

- **`getBucketCount(-3.4, 2.1, 1.5, 2);`&#x20;**→ should **return -1&#x20;**&#x73;ince the width parameter is invalid
- **`getBucketCount(3.4, 2.1, 1.5, 2);`** → should **return 3&#x20;**&#x73;ince the wall area is **7.14**, a single bucket can cover an area of **1.5** and Bob has 2 extra buckets home.
- **`getBucketCount(2.75, 3.25, 2.5, 1); `**→ should **return 3&#x20;**&#x73;ince the wall area is **8.9375, a&#x20;**&#x73;ingle bucket can cover an area of **2.5** and Bob has 1 extra bucket at home.





**2.&#x20;**&#x42;ob does not like to enter 0 for the **extraBuckets** parameter so he needs another method.



Write another overloaded method named **getBucketCount&#x20;**&#x77;ith 3 parameters namely **width, height, and areaPerBucket** (all of type **double**).



This method needs to return a value of type **int&#x20;**&#x74;hat represents the number of buckets that Bob needs to buy before going to work. To calculate the bucket count, refer to the notes below.



If one of the parameters **width, height or areaPerBucket** **is less or equal to 0,&#x20;**&#x74;he method needs to **return -1** to indicate an invalid value.



If all parameters are valid, the method needs to calculate the number of buckets and **return** it.



**Examples of input/output:&#xA0;**

- **`getBucketCount(-3.4, 2.1, 1.5);`&#x20;**→ should **return -1&#x20;**&#x73;ince the **width** parameter is invalid
- **`getBucketCount(3.4, 2.1, 1.5);`** → should **return 5&#x20;**&#x73;ince the wall area is **7.14**, and a single bucket can cover an area of **1.5.**
- **`getBucketCount(7.25, 4.3, 2.35);`&#x20;**→ should **return 14&#x20;**&#x73;ince the wall area is **31.175,&#x20;**&#x61;nd a single bucket can cover an area of **2.35**.



**3.&#x20;**&#x49;n some cases, Bob does not know the width and height of the wall but he knows the area of a wall. He needs you to write another method.



Write another overloaded method named **getBucketCount&#x20;**&#x77;ith 2 parameters namely, **area and areaPerBucket** (both of type **double**).



The method needs to return a value of type **int&#x20;**&#x74;hat represents the number of buckets that Bob needs to buy before going to work. To calculate the bucket count, refer to the notes below.



If one of the parameters **area&#x20;**&#x6F;&#x72;**&#x20;areaPerBucket** **is less or equal to 0,&#x20;**&#x74;h&#x65;**&#x20;**&#x6D;ethod needs to **return -1**to indicate an invalid value.



If all parameters are valid, the method needs to calculate the number of buckets and **return** it.



**Examples of input/output:&#xA0;**

- **`getBucketCount(3.4, 1.5);`&#x20;**→ should **return 3&#x20;**&#x73;ince the area is **3.4** and a single bucket can cover an area of **1.5**
- **`getBucketCount(6.26, 2.2);`** → should **return 3&#x20;**&#x73;ince the wall area is **6.26&#x20;**&#x61;nd a single bucket can cover an area of **2.2.**
- **`getBucketCount(3.26, 0.75);`&#x20;**→ should **return 5&#x20;**&#x73;ince the wall area is **3.26,&#x20;**&#x61;nd a single bucket can cover an area of **0.75** .

Do your best to help Bob [image](https://intrinsicservices.atlassian.net/wiki/s/651512973/6452/f589e3052a893fe253bec21ae759306a9006039c/_/images/icons/emoticons/smile.png).



**NOTE: Use the method** **Math.ceil** to round the number of calculated buckets **(double)** then convert it into an **int** before returning the value from the methods.


