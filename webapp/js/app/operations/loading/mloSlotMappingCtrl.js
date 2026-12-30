'use strict';
app.controller('mloSlotMappingCtrl', function($scope,$http,$location, logger,$state,utilsService,$window) {
    $scope.mloShortName = '';
    $scope.mloSlotMappingList = [];
    $scope.mloList = [];
    $scope.portIsoCodeList = [];
    $scope.portIsoCode = '';
    $scope.isPortShow = false;
    $scope.portwiseMloSlotMapList = [];
   
    $scope.objMloSlotMapping = {
    	       mloShortName : '',
    	       mloCode : '',
    	      isShow:false,
    	      slotCode : ''
    	    };
    $scope.mloObj = '';
    $scope.slotObj = '';
    $scope.isShow = false;
    $scope.deletedList=[];
   $scope.slotList = [];
    $http.get('app/mloslotmapping/getMloList').success(function(data) {
		$scope.mloList = data.mloList;
		$scope.portIsoCodeList = data.portIsoCodeList;
		$scope.slotList = data.slotList;
	});
    
    $scope.viewMloSlotMapping = function(){
        if($scope.objMloSlotMapping.mloCode != '' && $scope.objMloSlotMapping.slotCode){
            $scope.getMloSlotMappingList($scope.objMloSlotMapping.mloCode, $scope.objMloSlotMapping.slotCode);
            $scope.objMloSlotMapping.isShow = true;
          
            $scope.deletedList = [];
        }else{
            $scope.objMloSlotMapping.isShow = false;
            $scope.portIsoCodeList = [];
            $scope.mloSlotMappingList = [];
            $scope.deletedList = [];
            if($scope.objMloSlotMapping.mloCode == undefined || $scope.objMloSlotMapping.mloCode==null || $scope.objMloSlotMapping.mloCode == ''){
                logger.Error("Please Select Cust Short Name");
            }else if($scope.objMloSlotMapping.slotCode == undefined || $scope.objMloSlotMapping.slotCode == null || $scope.objMloSlotMapping.slotCode == ''){
                logger.Error("Please Select Slot");
            }
        }
    }
    
    $scope.$watch('objMloSlotMapping.mloCode', function(newValue, oldValue) {
        $scope.objMloSlotMapping.isShow = false;
        $scope.mloSlotMappingList = [];
        $scope.deletedList = [];
    });
    $scope.$watch('objMloSlotMapping.slotCode', function(newValue, oldValue) {
            $scope.objMloSlotMapping.isShow = false;
            $scope.mloSlotMappingList = [];
            $scope.deletedList = [];
    });
    
    $scope.getMloSlotMappingList = function(mloCode, slotCode) {

        $http({
            url: "app/mloslotmapping/getMloSlotMappingList", 
            method: "GET",
            params: {mloCode:mloCode,slotCode:slotCode}
         }).success(function(data) {
             $scope.mloSlotMappingList = [];
             var length = data.mloSlotMappingList.length;
             if(length > 0){
                 for(var index in data.mloSlotMappingList){
                     var mloSlotObj = data.mloSlotMappingList[index];
                     var mloSlotMapping = {
                             'portIsoCode' : mloSlotObj.portIsoCode,
                             'mloIsoCode' : mloSlotObj.mloIsoCode,
                             'tempportIsoCode' : mloSlotObj.tempportIsoCode ,
                             'tempMloIsoCode' : mloSlotObj.tempMloIsoCode ,
                             'isEdit':false,
                             'flag':'E',
                             'checked':false
                          };
                     $scope.mloSlotMappingList.push(mloSlotMapping);
                 }
             }
             for(var i=length; i<10; i++){
                 var mloSlotMapping = {
                         'portIsoCode' : '',
                         'mloIsoCode' : '',
                         'isEdit':true,
                         'flag':'S',
                         'checked':false
                      };
                 
                 $scope.mloSlotMappingList.push(mloSlotMapping);
              }
         });

    };
  
  
    $scope.save = function(mloSlotMapping, mloSlotMappingList) {
        
        var newMloSlotMappingList = [];
        var flag = true;
       for(var index in mloSlotMappingList){
            var objMloSMap = mloSlotMappingList[index];
           if((objMloSMap.portIsoCode == undefined || objMloSMap.portIsoCode == '')
                    && objMloSMap.mloIsoCode != undefined && objMloSMap.mloIsoCode != ''){
               flag = false;
                logger.logError("Please Select PortIsoCode");
               return flag;
            }else if(objMloSMap.portIsoCode != undefined && objMloSMap.portIsoCode != '' 
                    && (objMloSMap.mloIsoCode == undefined || objMloSMap.mloIsoCode == '')){
                flag = false;
                logger.logError("Please Enter MloIsoCode");
                return flag;
            }else if(objMloSMap.portIsoCode != undefined && objMloSMap.portIsoCode != ''){
                for(var jIndex=parseInt(index)+1; jIndex<mloSlotMappingList.length; jIndex++){
                    var innerMloSlotMap = mloSlotMappingList[jIndex];
                    if(innerMloSlotMap != undefined && innerMloSlotMap.portIsoCode != undefined && innerMloSlotMap.portIsoCode != ''){
                        if(objMloSMap.portIsoCode == innerMloSlotMap.portIsoCode && objMloSMap.mloIsoCode==innerMloSlotMap.mloIsoCode){
                            flag = false;
                            logger.logError("Port ISO Code and Customer ISO Code Mapping Already Exist.");
                            return false;
                        }
                    }
                }
                if(flag && objMloSMap.portIsoCode != undefined && objMloSMap.portIsoCode != '' 
                    && objMloSMap.mloIsoCode != undefined && objMloSMap.mloIsoCode != ''){
                    var mloSlotMap = {
                        'portIsoCode' : objMloSMap.portIsoCode,
                        'mloIsoCode' : objMloSMap.mloIsoCode,
                        'tempportIsoCode' : objMloSMap.tempportIsoCode ,
                        'tempMloIsoCode' : objMloSMap.tempMloIsoCode ,
                        'flag':objMloSMap.flag
                     };
                    newMloSlotMappingList.push(mloSlotMap);
                    flag = true;
                }
            }
        }
       if(flag && (mloSlotMapping.mloCode == undefined || mloSlotMapping.mloCode == '')){
           logger.logError("Please Select Cust Short Name");
           return false;
       }
       else if(flag && newMloSlotMappingList.length == 0 && $scope.deletedList.length > 0){
           flag = true;
       }else if(newMloSlotMappingList.length == 0){
           flag = false;
       }
        var data = {
            'mloCode' : mloSlotMapping.mloCode,
            'slotCode' : mloSlotMapping.slotCode,
            'mloSlotMappingList' : newMloSlotMappingList,
            'deletedList' :  $scope.deletedList
          };
        if(flag){
            $http({
                url: "app/mloslotmapping/saveMloSlotMapping", 
                method: "post",
                data: data,
                dataType : 'json',
                headers : {
                    'Accept' : 'application/json',
                    'Content-Type' : 'application/json'
                }
             }).success(function(data) {
                 if(data.message == "success"){
                     logger.logSuccess("Saved successfully");
                     $scope.objMloSlotMapping.mloCode = '';
                     $scope.objMloSlotMapping.slotCode = '';
                 }else if(data.message == "exists"){
                     logger.logError("Entered PortIsoCode and MloIsoCode already exists");
                 }
                 
             });
        }
    };
    $scope.deleteAll = function() {
        var index = 0;
        var tempList = [];
        var checkedCount = $('.bulk-delete:checked').length;
        if(checkedCount == 0){
            logger.logError("Please check checkbox to delete.");
        }else{
           var deleteConfirm = $window.confirm('Are you absolutely sure you want to delete?');
           if(deleteConfirm){
            $scope.mloSlotMappingList.forEach(function(mloSlotMap) {
                if (mloSlotMap.checked) {
                    if(mloSlotMap.flag != 'S'){
                        var mloSlotMapping = {
                                'portIsoCode' : mloSlotMap.portIsoCode,
                                'mloIsoCode' : mloSlotMap.mloIsoCode,
                                'flag':mloSlotMap.mloIsoCode,
                                'tempportIsoCode' : mloSlotMap.tempportIsoCode ,
                                'tempMloIsoCode' : mloSlotMap.tempMloIsoCode ,
                             };
                        $scope.deletedList.push(mloSlotMapping);
                     }
                    tempList.push(mloSlotMap);
                }
            });
            tempList.forEach(function(mloSlotMap) {
                var index =  $scope.mloSlotMappingList.indexOf(mloSlotMap);
                $scope.mloSlotMappingList.splice(index, 1);
            });
           }
        }
    };
  
	$scope.addRow = function() {
	    var mloSlotMapping = {
                'portIsoCode' : '',
                'mloIsoCode' : '',
                'portIsoCodeList' : $scope.portIsoCodeList ,
                'isEdit':true,
                'flag':'S'
             };
		$scope.mloSlotMappingList.push(mloSlotMapping);
	};
	$scope.editRow = function(row) {
	    row.isEdit = true;
	    row.flag = 'U';
    };
    $scope.cancelEdit = function(row) {
        row.portIsoCode  = row.tempportIsoCode;
        row.mloIsoCode  = row.tempMloIsoCode;
        row.isEdit = false;
        row.flag = 'E';
    };
	  $scope.removeRow = function(index,row) {
	      var deleteConfirm = $window.confirm('Are you absolutely sure you want to delete?');
          if(deleteConfirm){
		  if(row.flag != 'S'){
		      var mloSlotMapping = {
		                'portIsoCode' : row.portIsoCode,
		                'mloIsoCode' : row.mloIsoCode,
		                'flag':row.mloIsoCode,
		                'tempportIsoCode' : row.tempportIsoCode ,
                        'tempMloIsoCode' : row.tempMloIsoCode ,
		             };
		     $scope.deletedList.push(mloSlotMapping);
		  }
		  $scope.mloSlotMappingList.splice(index, 1);
          }
	  };
	
	
	    $scope.getMloSlotMapByPortIsoCode = function(portIsoCode) {

	        $http({
	            url: "app/mloslotmapping/getMloSlotMapByPortIsoCode", 
	            method: "post",
	            params: {portIsoCode:portIsoCode}
	         }).success(function(data) {
	             if(data.mloSlotMappingList.length > 0){
	                 $scope.portwiseMloSlotMapList = data.mloSlotMappingList;
	                 $scope.isPortShow = true;
	             }else{
	                 $scope.portwiseMloSlotMapList = [];
	             }
	            
	         });

	    };
	    
	    $scope.deleteMloSlotMapping = function(portIsoCode) {

            $http({
                url: "app/mloslotmapping/deleteMloSlotMapping", 
                method: "post",
                params: {portIsoCode:portIsoCode}
             }).success(function(data) {
                 if(data.message == "success"){
                     logger.logSuccess('Deleted Successfully');
                     $scope.portIsoCode = '';
                     $scope.isPortShow = false;
                 }else{
                     logger.logError('Please try again later')
                 }
             });

        };
	  
});

