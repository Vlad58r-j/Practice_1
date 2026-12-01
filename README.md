Во втором endpoint ничего не сказано про размер contact, поэтому я сделал его не как массив, а как одну запись.

В третьем endpoint необходимо использовав HttpStatus.Continue, но время выполнение запроса слишком долгое,
но если поставить HttpStatus.OK, тогда delay работает корректно. Либо я неправильно понял, что именно должно было быть

java -Xms2048m -Xmx4096m -jar {path_to_file}

java -Dspring.profiles.active=test1 -Xms2048m -Xmx4096m -jar {path_to_file}

java -Dspring.profiles.active=test2 -Xms2048m -Xmx4096m -jar {path_to_file}

Название комита неверно указал, хотел этот текст в Readme положить, в итоге ошибся и в текст комита положил
