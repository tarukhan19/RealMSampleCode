package com.demo.realmtest.model

import io.realm.kotlin.types.EmbeddedRealmObject

// Teacher 1 to 1 Address
// Teacher 1 to many courses
// Students many-to-many course

class Address : EmbeddedRealmObject {
    var fullName : String = ""
    var street : String = ""
    var houseNum : Int = 0
    var zip : Int = 0
    var city : String = ""
    var teacher : Teacher? = null
}