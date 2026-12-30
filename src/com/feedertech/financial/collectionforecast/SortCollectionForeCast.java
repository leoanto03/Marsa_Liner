package com.feedertech.financial.collectionforecast;

import java.util.Comparator;

public class SortCollectionForeCast implements Comparator<CollectionForecastBean>{
	 
    @Override
    public int compare(CollectionForecastBean e1, CollectionForecastBean e2) {
        if(e1.getAmount() < e2.getAmount()){
            return 1;
        } else {
            return -1;
        }
    }
}