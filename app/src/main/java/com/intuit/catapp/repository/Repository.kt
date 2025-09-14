package com.intuit.catapp.repository

import com.intuit.catapp.data.Breed
import com.intuit.catapp.data.ICatService
import com.intuit.catapp.room.Breedentity
import com.intuit.catapp.room.BreedsDao
import javax.inject.Inject

class Repository @Inject constructor(private val service: ICatService, private val databasedao: BreedsDao) {

    suspend fun getBreeds(): List<Breed>{
        val result=databasedao.getAllBreeds()
        if(result.isEmpty()){
            val breeds=service.getBreeds()
            cache(breeds)
            return breeds
        }else{
            return result.map {
                Breed(it.id,it.name,it.reference_image_id)
            }
        }

    }

    suspend fun cache(breeds: List<Breed>) {
        val list: MutableList<Breedentity> = mutableListOf()
        for(it in breeds){
            list.add(Breedentity(no=1,id=it.id,name=it.name,reference_image_id=it.referenceImageId))
        }
        databasedao.insertBreeds(list)
    }


}