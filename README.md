### 1. 유저 API<br>
#### 1.1 유저 생성(회원가입)<br>
| 항목 | 설명 |
| :--- | :--- |
|URL| `POST /signup`|
|Request Body| `name` (String 필수)<br> `email` (String 이메일 형식)<br> `password` (String 8글자 이상)|
|Response| `201 Created`|
|Response Body | `id`, `name`, `email`|
|Error | `400 Bad Request`|

<br><br>
#### 1.2 로그인<br>
| 항목 | 설명 |
| :--- | :--- |
|URL| `POST /login`|
|Request Body| `email` (String 이메일 형식)<br> `password` (String 8글자 이상)<br>|
|Response| `200 OK`|
|Response Body | `id`, `name`|
|Error | `400 Bad Request`|

<br><br>
#### 1.3 유저 목록 조회<br>
| 항목 | 설명 |
| :--- | :--- |
|URL| `GET /users`|
|Response| `200 OK`|
|Response Body | `id`, `name`, `email`|

<br><br>
#### 1.4 유저 단건 조회<br>
| 항목 | 설명 |
| :--- | :--- |
|URL| `GET /users/{userId}`|
|Path Variable| `userId`(Long 필수)|
|Response| `200 OK`|
|Response Body | `id`, `name`, `email`|
|Error| `400 Bad Request`|

<br><br>
#### 1.5 유저 수정<br>
| 항목 | 설명 |
| :--- | :--- |
|URL| `PUT /users/{userId}`|
|Path Variable| `userId`(Long 필수)|
|Request Body| `name`, `email`, `password`|
|Response| `200 OK`|
|Response Body | `id`, `name`, `email`|
|Error| `400 Bad Request`|

<br><br>
#### 1.6 유저 삭제<br>
| 항목 | 설명 |
| :--- | :--- |
|URL| `DELETE /users/{userId}`|
|Path Variable| `userId`(Long 필수)|
|Response| `204 No Content`|
|Error| `400 Bad Request`|

<br><br>
### 2. 일정 API
#### 2.1 일정 생성<br>
| 항목 | 설명 |
| :--- | :--- |
|URL| `POST /dates`|
|Request Body| `userId` (String 필수)<br> `author` (String 4글자 이내)<br> `title` (String 10글자 이내)<br> `content`(String)|
|Response| `201 Created`|
|Response Body | `id`, `author`, `title`, `content`, `createdAt`, `modifiendAt`|
|Error | `400 Bad Request`|

<br><br>
#### 2.2 일정 목록 조회<br>
| 항목 | 설명 |
| :--- | :--- |
|URL| `GET /dates`|
|Response| `200 OK`|
|Response Body | `id`, `author`, `title`, `content`, `createdAt`, `modifiendAt`|

<br><br>
#### 2.3 일정 단건 조회<br>
| 항목 | 설명 |
| :--- | :--- |
|URL| `GET /dates/{dateId}`|
|Path Variable| `dateId`(Long 필수)|
|Response| `200 OK`|
|Response Body | `id`, `author`, `title`, `content`, `createdAt`, `modifiendAt`|
|Error| `400 Bad Request`|

<br><br>
#### 2.4 일정 수정<br>
| 항목 | 설명 |
| :--- | :--- |
|URL| `PUT /dates/{dateId}`|
|Path Variable| `userId`(Long 필수)|
|Request Body| `author`, `title`|
|Response| `200 OK`|
|Response Body | `id`, `author`, `title`|
|Error| `400 Bad Request`|

<br><br>
#### 2.5 일정 삭제<br>
| 항목 | 설명 |
| :--- | :--- |
|URL| `DELETE /dates/{dateId}`|
|Path Variable| `userId`(Long 필수)|
|Response| `204 No Content`|
|Error| `400 Bad Request`|


### ERD
![Scheduler.png](../Pictures/Screenshots/Scheduler.png)