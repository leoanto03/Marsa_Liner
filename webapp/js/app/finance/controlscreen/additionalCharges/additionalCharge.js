app.controller('additionalChargeListCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, 
        $modal, utilsService, $filter, sharedProperties, $state, disbursementService,$controller ) {  

   // $scope.pageCounters = [ 5, 10, 20, 50, 100, 500, 1000 ];
    $scope.index = [];
    $scope.checked = [];
    var index = "";
    $scope.itemsByPage = 150;
    $scope.hideUploadIcon = true;
    $scope.isTax = false;

    $scope.tempList = [];

    $scope.isAgent = true

    // Add
    $scope.add = function() {
        $state.go('app.operations.additionalCharge.add', {
            isedit : false
        });
    };

    $scope.edit = function(obj) {

            $state.go('app.operations.additionalCharge.edit', {
                acId : obj.acId,
                isedit : true
            });
        

    };
    
    
    $scope.view = function(obj) {

        $state.go('app.operations.additionalCharge.view', {
            acId : obj.acId,
            isview : true
        });
    

};

    $scope.deleteRow = function(disbursemnetCode, index) {
        ngDialog.openConfirm().then(function() {
            $http.post('app/additionalChargeDA/delete', disbursemnetCode.acId).success(function(data) {
                if (data) {
                    $scope.rowCollection.splice(index, 1);
                    logger.logSuccess("Deleted Successfully.");
                } else {
                    logger.logError("Please try again later.");
                }
            }).error(function(data) {
                logger.logSuccess("Please try again later.");
            });
        }, function(reason) {
            console.log('Modal promise rejected. Reason: ', reason);
        });
    };

    
    
    $scope.getTranslationList = function() {
        
        $scope.dataLoopCount = 0;
        $scope.showEmptyLabel = false;
        $scope.from = 0;
        $scope.to = 100;
        $scope.rowCollection = [];
        
        var url = 'app/additionalChargeDA/list?limit=' + $scope.from + '&offset=' + $scope.to;
        $http.get(url).success(function(data) {
            console.log(data);
            if (data.success == true) {
                //forloop
                
                   
                $scope.rowCollection = $scope.rowCollection.concat(data.disbursementAccountingList);

               


            }
        });
    };

    $scope.getTranslationList();
    $scope.viewAllocation = function(disbObj) {
        
        console.log("View Alloc ");
        console.log(disbObj);
        disbursementService.setObject(disbObj);
        $location.path('/controlscreen/provisionalAccountsAdd');
    };

});


app.controller('additionalChargeCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal,
        utilsService, $filter, sharedProperties, $state, $stateParams, validationService, toaster, $window,$controller,$injector) {   
    $scope.additionalCharge = {
       
            acId : '',
        costType : '',
        vesselName : '',
        vesselCode : '',
        month : 0,
        year : 0,
        voyageNo : '',
        disbursementMode : 'F',
        portName : '',
        portCode : '',
        portSequence : 0,
        agentName : '',
        slotAccName : '',
        slotAccCode : 'BA1000',
        partyInvoiceNo : '',
        partyInvoiceDate : '',
        purchaseNo : '',
        dueDate : '',
        currencyCode : '',
        currencyName : '',
        exchangeRate : 0.0,
        amountLocal : 0.0,
        amountUsd : 0.0,
        description : '',
        arrivalDate : '',
        sailedDate : '',
        grt : 0,
        nrt : 0,
        status : '',
        submit:'',
        createdBy : '',
        submittedBy : '',
        monthOfYear : '',
        containerList : [],
        credittables : [],
        operationtables : [],

        delDtlIds : [],
        totalLocalAmount : 0.0,
        totalUsdAmount : 0.0,
        grandTotalLocalAmount : 0.0,
        grandTotalUsdAmount : 0.0,
        outBoundLaden : 0,
        outBoundEmpty : 0,
        inBoundLaden : 0,
        inBoundEmpty : 0,
        outBoundLaden40 : 0,
        outBoundEmpty40 : 0,
        inBoundLaden40 : 0,
        inBoundEmpty40 : 0,
        indiaPort : false,
        status :'',
        files : [],
        message : ''

    };
    $scope.serviceTaxPerc = 14.0;
    $scope.swachhBharatTaxPerc = 0.5;
    $scope.krishiKalyanTaxPerc = 0.5;
    $scope.iGSTPerc = 18.0;
    $scope.sGSTPerc = 9.0;
    $scope.cGSTPerc = 9.0;
    $scope.isEdit = $stateParams.isedit;
    $scope.isBoxCommision = false;
    $scope.tempDropDownObj = {};
    $scope.chareList = [];
    $scope.fromCurrency = 0;
    $scope.toCurrency = 0;
    $scope.editSupplierCode = "";
   
    
    
$scope.costTypeList=[
        
        { id: 'Tally', text: 'Tally' },
        { id: 'Lashing', text: 'Lashing' }
      
  ]


    $scope.cancel = function() {
    $state.go('app.operations.additionalCharge')
};
 
    /// Tally Charges list
        $scope.additionalChargeList =[]
        
        
        /*$http.post('app/additionalChargeDA/additionalCharge', $scope.additionalCharge).success(function(data) {
            console.log(data);
                       
            $scope.additionalChargeList = data; 
            
        });*/

//if ($stateParams.isedit == 'false') {
    $scope.$watch('additionalCharge.costType', function(newValue, oldValue) {
            if (newValue != '' && newValue != undefined) {
                $scope.additionalCharge.costType = newValue
                $http.post('app/additionalChargeDA/additionalCharge', $scope.additionalCharge).success(function(datas) {
                    console.log(datas);
                        $scope.additionalChargeList = datas;
                        $scope.additionalChargeList1 = datas;
                    
                }).error(function(data) {

                });
            }  
        
       

    });  
        
//}

        
        $scope.checkm20 = function(index,value){
            var value = parseInt(value);
            if($scope.loadList.length>0){
                /*if(value<=$scope.loadList[0].m20){
                    
                }else{
                    $scope.additionalChargeList[index].m20 = null;
                    logger.logError("Qty should not increase than FLS.");    
                }*/ 
                
                var load = $scope.loadList[0].m20;
                var m20 = ""; 
                for(i=0;i<$scope.additionalChargeList.length;i++){
                    
                    if($scope.additionalChargeList[i].m20 != null && $scope.additionalChargeList[i].m20 != ""){
                        if(m20==""){
                            m20 = parseInt($scope.additionalChargeList[i].m20);
                        }else{
                            m20 += parseInt($scope.additionalChargeList[i].m20);
                        }   
                    }
                    
                    
                }
                if(m20>load){
                    $scope.additionalChargeList[index].m20 = null;
                    logger.logError("Qty should not increase than FLS.");
                    
                    
                }
            }else{
                $scope.additionalChargeList[index].m20 = null;
                logger.logError("Qty should not increase than FLS."); 
            }
              
         }
        
        
        $scope.checkm40 = function(index,value){
            var value = parseInt(value);
            if($scope.loadList.length>0){
                /*if(value<=$scope.loadList[0].m40){
                    
                }else{
                    $scope.additionalChargeList[index].m40 = null;
                    logger.logError("Qty should not increase than FLS.");    
                }*/ 
                
                var load = $scope.loadList[0].m40;
                var m40 = ""; 
                for(i=0;i<$scope.additionalChargeList.length;i++){
                    if($scope.additionalChargeList[i].m40 != null && $scope.additionalChargeList[i].m40 != ""){
                        if(m40==""){
                            m40 = parseInt($scope.additionalChargeList[i].m40);
                        }else{
                            m40 += parseInt($scope.additionalChargeList[i].m40);
                        }  
                    }

                }
                if(m40>load){
                    $scope.additionalChargeList[index].m40 = null;
                    logger.logError("Qty should not increase than FLS.");
                    
                    
                }
            }else{
                $scope.additionalChargeList[index].m40 = null;
                logger.logError("Qty should not increase than FLS."); 
            }
              
         }
        
        $scope.checkm45 = function(index,value){
            var value = parseInt(value);
            if($scope.loadList.length>0){
                /*if(value<=$scope.loadList[0].m45){
                    
                }else{
                    $scope.additionalChargeList[index].m45 = null;
                    logger.logError("Qty should not increase than FLS.");    
                }*/ 
                var load = $scope.loadList[0].m45;
                var m45 = ""; 
                for(i=0;i<$scope.additionalChargeList.length;i++){
                    if($scope.additionalChargeList[i].m45 != null && $scope.additionalChargeList[i].m45 != ""){
                        if(m45==""){
                            m45 = parseInt($scope.additionalChargeList[i].m45);
                        }else{
                            m45 += parseInt($scope.additionalChargeList[i].m45);
                        }  
                    }

                }
                if(m45>load){
                    $scope.additionalChargeList[index].m45 = null;
                    logger.logError("Qty should not increase than FLS.");
                    
                }
            }else{
                $scope.additionalChargeList[index].m45 = null;
                logger.logError("Qty should not increase than FLS.");  
            }
              
         }
        
        
        $scope.checkd20 = function(index,value){
            var value = parseInt(value);
            if($scope.loadList.length>0){
                /*if(value<=$scope.loadList[0].d20){
                    
                }else{
                    $scope.additionalChargeList[index].d20 = null;
                    logger.logError("Qty should not increase than FLS.");    
                } */
                var load = $scope.loadList[0].d20;
                var d20 = ""; 
                for(i=0;i<$scope.additionalChargeList.length;i++){
                    if($scope.additionalChargeList[i].d20 != null && $scope.additionalChargeList[i].d20 != ""){
                        if(d20==""){
                            d20 = parseInt($scope.additionalChargeList[i].d20);
                        }else{
                            d20 += parseInt($scope.additionalChargeList[i].d20);
                        }  
                    }

                }
                if(d20>load){
                    $scope.additionalChargeList[index].d20 = null;
                    logger.logError("Qty should not increase than FLS.");
                    
                }
            }else{
                $scope.additionalChargeList[index].d20 = null;
                logger.logError("Qty should not increase than FLS.");  
            }
              
         }
        
        
        $scope.checkd40 = function(index,value){
            var value = parseInt(value);
            if($scope.loadList.length>0){
                /*if(value<=$scope.loadList[0].d40){
                    
                }else{
                    $scope.additionalChargeList[index].d40 = null;
                    logger.logError("Qty should not increase than FLS.");    
                }*/ 
                
                var load = $scope.loadList[0].d40;
                var d40 = ""; 
                for(i=0;i<$scope.additionalChargeList.length;i++){
                    if($scope.additionalChargeList[i].d40 != null && $scope.additionalChargeList[i].d40 != ""){
                        if(d40==""){
                            d40 = parseInt($scope.additionalChargeList[i].d40);
                        }else{
                            d40 += parseInt($scope.additionalChargeList[i].d40);
                        }   
                    }
                    
                }
                if(d40>load){
                    $scope.additionalChargeList[index].d40 = null;
                    logger.logError("Qty should not increase than FLS.");
                    
                }
            }else{
                $scope.additionalChargeList[index].d40 = null;
                logger.logError("Qty should not increase than FLS."); 
            }
              
         }
        
        $scope.checkd45 = function(index,value){
            var value = parseInt(value);
            if($scope.loadList.length>0){
                /*if(value<=$scope.loadList[0].d45){
                    
                }else{
                    $scope.additionalChargeList[index].d45 = null;
                    logger.logError("Qty should not increase than FLS.");    
                }*/
                var load = $scope.loadList[0].d45;
                var d45 = ""; 
                for(i=0;i<$scope.additionalChargeList.length;i++){
                    if($scope.additionalChargeList[i].d45 != null && $scope.additionalChargeList[i].d45 != ""){

                        if(d45==""){
                            d45 = parseInt($scope.additionalChargeList[i].d45);
                        }else{
                            d45 += parseInt($scope.additionalChargeList[i].d45);
                        }
                            
                    }

                }
                if(d45>load){
                    $scope.additionalChargeList[index].d45 = null;
                    logger.logError("Qty should not increase than FLS.");
                    
                }
            }else{
                $scope.additionalChargeList[index].d45 = null;
                logger.logError("Qty should not increase than FLS."); 
            }
              
         }
        
        
        $scope.checkr20 = function(index,value){
            var value = parseInt(value);
            if($scope.loadList.length>0){
                /*if(value<=$scope.loadList[0].r20){
                    
                }else{
                    $scope.additionalChargeList[index].r20 = null;
                    logger.logError("Qty should not increase than FLS.");    
                } */
                var load = $scope.loadList[0].r20;
                var r20 = ""; 
                for(i=0;i<$scope.additionalChargeList.length;i++){
                    if($scope.additionalChargeList[i].r20 != null && $scope.additionalChargeList[i].r20 != ""){

                        if(r20==""){
                            r20 = parseInt($scope.additionalChargeList[i].r20);
                        }else{
                            r20 += parseInt($scope.additionalChargeList[i].r20);
                        }   
                    }
                    
                }
                if(r20>load){
                    $scope.additionalChargeList[index].r20 = null;
                    logger.logError("Qty should not increase than FLS.");
                    
                }
            }else{
                $scope.additionalChargeList[index].r20 = null;
                logger.logError("Qty should not increase than FLS.");  
            }
              
         }
        
        
        $scope.checkr40 = function(index,value){
            var value = parseInt(value);
            if($scope.loadList.length>0){
                /*if(value<=$scope.loadList[0].r40){
                    
                }else{
                    $scope.additionalChargeList[index].r40 = null;
                    logger.logError("Qty should not increase than FLS.");    
                }*/ 
                var load = $scope.loadList[0].r40;
                var r40 = ""; 
                for(i=0;i<$scope.additionalChargeList.length;i++){
                    if($scope.additionalChargeList[i].r40 != null && $scope.additionalChargeList[i].r40 != ""){

                        if(r40==""){
                            r40 = parseInt($scope.additionalChargeList[i].r40);
                        }else{
                            r40 += parseInt($scope.additionalChargeList[i].r40);
                        }
                          
                    }
 
                }
                if(r40>load){
                    $scope.additionalChargeList[index].r40 = null;
                    logger.logError("Qty should not increase than FLS.");
                    
                }
            }else{
                $scope.additionalChargeList[index].r40 = null;
                logger.logError("Qty should not increase than FLS."); 
            }
              
         }
        
        
        $scope.checkoog20 = function(index,value){
            var value = parseInt(value);
            if($scope.loadList.length>0){
                /*if(value<=$scope.loadList[0].oog20){
                    
                }else{
                    $scope.additionalChargeList[index].oog20 = null;
                    logger.logError("Qty should not increase than FLS.");    
                }*/ 
                var load = $scope.loadList[0].oog20;
                var oog20 = ""; 
                for(i=0;i<$scope.additionalChargeList.length;i++){
                    if($scope.additionalChargeList[i].oog20 != null && $scope.additionalChargeList[i].oog20 != ""){

                        if(oog20==""){
                            oog20 = parseInt($scope.additionalChargeList[i].oog20);
                        }else{
                            oog20 += parseInt($scope.additionalChargeList[i].oog20);
                        }
                           
                    }

                }
                if(oog20>load){
                    $scope.additionalChargeList[index].oog20 = null;
                    logger.logError("Qty should not increase than FLS.");
                    
                }
            }else{
                $scope.additionalChargeList[index].oog20 = null;
                logger.logError("Qty should not increase than FLS.");   
            }
              
         }
        
        
        $scope.checkoog40 = function(index,value){
            var value = parseInt(value);
            if($scope.loadList.length>0){
                /*if(value<=$scope.loadList[0].oog40){
                    
                }else{
                    $scope.additionalChargeList[index].oog40 = null;
                    logger.logError("Qty should not increase than FLS.");    
                }*/ 
                var load = $scope.loadList[0].oog40;
                var oog40 = ""; 
                for(i=0;i<$scope.additionalChargeList.length;i++){
                    if($scope.additionalChargeList[i].oog40 != null && $scope.additionalChargeList[i].oog40 != ""){

                        if(oog40==""){
                            oog40 = parseInt($scope.additionalChargeList[i].oog40);
                        }else{
                            oog40 += parseInt($scope.additionalChargeList[i].oog40);
                        }
                         
                    }
  
                }
                if(oog40>load){
                    $scope.additionalChargeList[index].oog40 = null;
                    logger.logError("Qty should not increase than FLS.");
                    
                }
            }else{
                $scope.additionalChargeList[index].oog40 = null;
                logger.logError("Qty should not increase than FLS.");  
            }
              
         }
        
        
        $scope.checkimco20 = function(index,value){
            var value = parseInt(value);
            if($scope.loadList.length>0){
                /*if(value<=$scope.loadList[0].imco20){
                    
                }else{
                    $scope.additionalChargeList[index].imco20 = null;
                    logger.logError("Qty should not increase than FLS.");    
                }*/ 
                var load = $scope.loadList[0].imco20;
                var imco20 = ""; 
                for(i=0;i<$scope.additionalChargeList.length;i++){
                    if($scope.additionalChargeList[i].imco20 != null && $scope.additionalChargeList[i].imco20 != ""){

                        if(imco20==""){
                            imco20 = parseInt($scope.additionalChargeList[i].imco20);
                        }else{
                            imco20 += parseInt($scope.additionalChargeList[i].imco20);
                        }
                          
                    }

                }
                if(imco20>load){
                    $scope.additionalChargeList[index].imco20 = null;
                    logger.logError("Qty should not increase than FLS.");
                    
                }
            }else{
                $scope.additionalChargeList[index].imco20 = null;
                logger.logError("Qty should not increase than FLS.");  
            }
              
         }
        
        
        $scope.checkimco40 = function(index,value){
            var value = parseInt(value);
            if($scope.loadList.length>0){
                /*if(value<=$scope.loadList[0].imco40){
                    
                }else{
                    $scope.additionalChargeList[index].imco40 = null;
                    logger.logError("Qty should not increase than FLS.");    
                }*/ 
                var load = $scope.loadList[0].imco40;
                var imco40 = ""; 
                for(i=0;i<$scope.additionalChargeList.length;i++){
                    if($scope.additionalChargeList[i].imco40 != null && $scope.additionalChargeList[i].imco40 != ""){

                        if(imco40==""){
                            imco40 = parseInt($scope.additionalChargeList[i].imco40);
                        }else{
                            imco40 += parseInt($scope.additionalChargeList[i].imco40);
                        }
                         
                    }

                }
                if(imco40>load){
                    $scope.additionalChargeList[index].imco40 = null;
                    logger.logError("Qty should not increase than FLS.");
                    
                }
            }else{
                $scope.additionalChargeList[index].imco40 = null;
                logger.logError("Qty should not increase than FLS."); 
            }
              
         }
        
        
        $scope.checkflexi20 = function(index,value){
            var value = parseInt(value);
            if($scope.loadList.length>0){
                /*if(value<=$scope.loadList[0].flexi20){
                    
                }else{
                    $scope.additionalChargeList[index].flexi20 = null;
                    logger.logError("Qty should not increase than FLS.");    
                }*/
                var load = $scope.loadList[0].flexi20;
                var flexi20 = ""; 
                for(i=0;i<$scope.additionalChargeList.length;i++){
                    if($scope.additionalChargeList[i].flexi20 != null && $scope.additionalChargeList[i].flexi20 != ""){

                        if(flexi20==""){
                            flexi20 = parseInt($scope.additionalChargeList[i].flexi20);
                        }else{
                            flexi20 += parseInt($scope.additionalChargeList[i].flexi20);
                        }
                        
                    }
 
                }
                if(flexi20>load){
                    $scope.additionalChargeList[index].flexi20 = null;
                    logger.logError("Qty should not increase than FLS.");
                    
                }
            }else{
                $scope.additionalChargeList[index].flexi20 = null;
                logger.logError("Qty should not increase than FLS.");
            }
              
         }
        
        
        $scope.checkflexi40 = function(index,value){
            var value = parseInt(value);
            if($scope.loadList.length>0){
                /*if(value<=$scope.loadList[0].flexi40){
                    
                }else{
                    $scope.additionalChargeList[index].flexi40 = null;
                    logger.logError("Qty should not increase than FLS.");    
                }*/
                var load = $scope.loadList[0].flexi40;
                var flexi40 = ""; 
                for(i=0;i<$scope.additionalChargeList.length;i++){
                    if($scope.additionalChargeList[i].flexi40 != null && $scope.additionalChargeList[i].flexi40 != ""){

                        if(flexi40==""){
                            flexi40 = parseInt($scope.additionalChargeList[i].flexi40);
                        }else{
                            flexi40 += parseInt($scope.additionalChargeList[i].flexi40);
                        }
                      
                    }
  
                }
                if(flexi40>load){
                    $scope.additionalChargeList[index].flexi40 = null;
                    logger.logError("Qty should not increase than FLS.");
                    
                }
            }else{
                $scope.additionalChargeList[index].flexi40 = null;
                logger.logError("Qty should not increase than FLS."); 
            }
              
         }
        
        
        $scope.checkdi20 = function(index,value){
            var value = parseInt(value);
            if($scope.loadList.length>0){
                /*if(value<=$scope.loadList[0].di20){
                    
                }else{
                    $scope.additionalChargeList[index].di20 = null;
                    logger.logError("Qty should not increase than FLS.");    
                }*/
                var load = $scope.loadList[0].di20;
                var di20 = ""; 
                for(i=0;i<$scope.additionalChargeList.length;i++){
                    if($scope.additionalChargeList[i].di20 != null && $scope.additionalChargeList[i].di20 != ""){

                        if(di20==""){
                            di20 = parseInt($scope.additionalChargeList[i].di20);
                        }else{
                            di20 += parseInt($scope.additionalChargeList[i].di20);
                        }
                       
                    }
 
                }
                if(di20>load){
                    $scope.additionalChargeList[index].di20 = null;
                    logger.logError("Qty should not increase than FLS.");
                    
                }
            }else{
                $scope.additionalChargeList[index].di20 = null;
                logger.logError("Qty should not increase than FLS.");  
            }
              
         }
        
        
        $scope.checkdi40 = function(index,value){
            var value = parseInt(value);
            if($scope.loadList.length>0){
                /*if(value<=$scope.loadList[0].di40){
                    
                }else{
                    $scope.additionalChargeList[index].di40 = null;
                    logger.logError("Qty should not increase than FLS.");    
                }*/ 
                var load = $scope.loadList[0].di40;
                var di40 = ""; 
                for(i=0;i<$scope.additionalChargeList.length;i++){
                    if($scope.additionalChargeList[i].di40 != null && $scope.additionalChargeList[i].di40 != ""){

                        if(di40==""){
                            di40 = parseInt($scope.additionalChargeList[i].di40);
                        }else{
                            di40 += parseInt($scope.additionalChargeList[i].di40);
                        }
                         
                    }

                }
                if(di40>load){
                    $scope.additionalChargeList[index].di40 = null;
                    logger.logError("Qty should not increase than FLS.");
                    
                }
            }else{
                $scope.additionalChargeList[index].di40 = null;
                logger.logError("Qty should not increase than FLS.");
            }
              
         }
        
        
        ////// Discharge
        
        
        $scope.checkm20D = function(index,value){
            var value = parseInt(value);
            if($scope.dischargeList.length>0){
                /*if(value<=$scope.dischargeList[0].m20){
                    
                }else{
                    $scope.additionalChargeList1[index].m20D = null;
                    logger.logError("Qty should not increase than FLS.");    
                } */
                var discharge = $scope.dischargeList[0].m20;
                var m20 = ""; 
                for(i=0;i<$scope.additionalChargeList1.length;i++){
                    if($scope.additionalChargeList1[i].m20D != null && $scope.additionalChargeList1[i].m20D != ""){
                        
                        if(m20==""){
                            m20 = parseInt($scope.additionalChargeList1[i].m20D);
                        }else{
                            m20 += parseInt($scope.additionalChargeList1[i].m20D);
                        }
                        
                    }
 
                }
                if(m20>discharge){
                    $scope.additionalChargeList1[index].m20D = null;
                    logger.logError("Qty should not increase than FLS.");
                    
                }
            }else{
                $scope.additionalChargeList1[index].m20D = null;
                logger.logError("Qty should not increase than FLS."); 
            }
              
         }
        
        
        $scope.checkm40D = function(index,value){
            var value = parseInt(value);
            if($scope.dischargeList.length>0){
                /*if(value<=$scope.dischargeList[0].m40){
                    
                }else{
                    $scope.additionalChargeList1[index].m40D = null;
                    logger.logError("Qty should not increase than FLS.");    
                }*/ 
                var discharge = $scope.dischargeList[0].m40;
                var m40 = ""; 
                for(i=0;i<$scope.additionalChargeList1.length;i++){
                    if($scope.additionalChargeList1[i].m40D != null && $scope.additionalChargeList1[i].m40D != ""){

                        if(m40==""){
                            m40 = parseInt($scope.additionalChargeList1[i].m40D);
                        }else{
                            m40 += parseInt($scope.additionalChargeList1[i].m40D);
                        } 
                    }

                }
                if(m40>discharge){
                    $scope.additionalChargeList1[index].m40D = null;
                    logger.logError("Qty should not increase than FLS.");
                    
                }
            }else{
                $scope.additionalChargeList1[index].m40D = null;
                logger.logError("Qty should not increase than FLS."); 
            }
              
         }
        
        $scope.checkm45D = function(index,value){
            var value = parseInt(value);
            if($scope.dischargeList.length>0){
                /*if(value<=$scope.dischargeList[0].m45){
                    
                }else{
                    $scope.additionalChargeList1[index].m45D = null;
                    logger.logError("Qty should not increase than FLS.");    
                }*/ 
                var discharge = $scope.dischargeList[0].m45;
                var m45 = ""; 
                for(i=0;i<$scope.additionalChargeList1.length;i++){
                    if($scope.additionalChargeList1[i].m45D != null && $scope.additionalChargeList1[i].m45D != ""){

                        if(m45==""){
                            m45 = parseInt($scope.additionalChargeList1[i].m45D);
                        }else{
                            m45 += parseInt($scope.additionalChargeList1[i].m45D);
                        } 
                    }
                    
                }
                if(m45>discharge){
                    $scope.additionalChargeList1[index].m45D = null;
                    logger.logError("Qty should not increase than FLS.");
                    
                }
            }else{
                $scope.additionalChargeList1[index].m45D = null;
                logger.logError("Qty should not increase than FLS.");  
            }
              
         }
        
        
        $scope.checkd20D = function(index,value){
            var value = parseInt(value);
            if($scope.dischargeList.length>0){
                /*if(value<=$scope.dischargeList[0].d20){
                    
                }else{
                    $scope.additionalChargeList1[index].d20D = null;
                    logger.logError("Qty should not increase than FLS.");    
                }*/ 
                var discharge = $scope.dischargeList[0].d20;
                var d20 = ""; 
                for(i=0;i<$scope.additionalChargeList1.length;i++){
                    if($scope.additionalChargeList1[i].d20D != null && $scope.additionalChargeList1[i].d20D != ""){

                        if(d20==""){
                            d20 = parseInt($scope.additionalChargeList1[i].d20D);
                        }else{
                            d20 += parseInt($scope.additionalChargeList1[i].d20D);
                        }
                    }
                    
                }
                if(d20>discharge){
                    $scope.additionalChargeList1[index].d20D = null;
                    logger.logError("Qty should not increase than FLS.");
                    
                }
            }else{
                $scope.additionalChargeList1[index].d20D = null;
                logger.logError("Qty should not increase than FLS.");  
            }
              
         }
        
        
        $scope.checkd40D = function(index,value){
            var value = parseInt(value);
            if($scope.dischargeList.length>0){
                /*if(value<=$scope.dischargeList[0].d40){
                    
                }else{
                    $scope.additionalChargeList1[index].d40D = null;
                    logger.logError("Qty should not increase than FLS.");    
                }*/ 
                var discharge = $scope.dischargeList[0].d40;
                var d40 = ""; 
                for(i=0;i<$scope.additionalChargeList1.length;i++){
                    if($scope.additionalChargeList1[i].d40D != null && $scope.additionalChargeList1[i].d40D != ""){

                        if(d40==""){
                            d40 = parseInt($scope.additionalChargeList1[i].d40D);
                        }else{
                            d40 += parseInt($scope.additionalChargeList1[i].d40D);
                        }
                         
                    }

                }
                if(d40>discharge){
                    $scope.additionalChargeList1[index].d40D = null;
                    logger.logError("Qty should not increase than FLS.");
                    
                }
            }else{
                $scope.additionalChargeList1[index].d40D = null;
                logger.logError("Qty should not increase than FLS."); 
            }
              
         }
        
        $scope.checkd45D = function(index,value){
            var value = parseInt(value);
            if($scope.dischargeList.length>0){
                /*if(value<=$scope.dischargeList[0].d45){
                    
                }else{
                    $scope.additionalChargeList1[index].d45D = null;
                    logger.logError("Qty should not increase than FLS.");    
                } */
                var discharge = $scope.dischargeList[0].d45;
                var d45 = ""; 
                for(i=0;i<$scope.additionalChargeList1.length;i++){
                    if($scope.additionalChargeList1[i].d45D != null && $scope.additionalChargeList1[i].d45D != ""){
                        
                        if(d45==""){
                            d45 = parseInt($scope.additionalChargeList1[i].d45D);
                        }else{
                            d45 += parseInt($scope.additionalChargeList1[i].d45D);
                        }
                        
                    }

                   
                }
                if(d45>discharge){
                    $scope.additionalChargeList1[index].d45D = null;
                    logger.logError("Qty should not increase than FLS.");
                    
                }
            }else{
                $scope.additionalChargeList1[index].d45D = null;
                logger.logError("Qty should not increase than FLS."); 
            }
              
         }
        
        
        $scope.checkr20D = function(index,value){
            var value = parseInt(value);
            if($scope.dischargeList.length>0){
                /*if(value<=$scope.dischargeList[0].r20){
                    
                }else{
                    $scope.additionalChargeList1[index].r20D = null;
                    logger.logError("Qty should not increase than FLS.");    
                }*/ 
                var discharge = $scope.dischargeList[0].r20;
                var r20 = ""; 
                for(i=0;i<$scope.additionalChargeList1.length;i++){
                    if($scope.additionalChargeList1[i].r20D != null && $scope.additionalChargeList1[i].r20D != ""){

                        if(r20==""){
                            r20 = parseInt($scope.additionalChargeList1[i].r20D);
                        }else{
                            r20 += parseInt($scope.additionalChargeList1[i].r20D);
                        }
                    }

                    
                }
                if(r20>discharge){
                    $scope.additionalChargeList1[index].r20D = null;
                    logger.logError("Qty should not increase than FLS.");
                    
                }
            }else{
                $scope.additionalChargeList1[index].r20D = null;
                logger.logError("Qty should not increase than FLS.");  
            }
              
         }
        
        
        $scope.checkr40D = function(index,value){
            var value = parseInt(value);
            if($scope.dischargeList.length>0){
                /*if(value<=$scope.dischargeList[0].r40){
                    
                }else{
                    $scope.additionalChargeList1[index].r40D = null;
                    logger.logError("Qty should not increase than FLS.");    
                }*/
                var discharge = $scope.dischargeList[0].r40;
                var r40 = ""; 
                for(i=0;i<$scope.additionalChargeList1.length;i++){
                    if($scope.additionalChargeList1[i].r40D != null && $scope.additionalChargeList1[i].r40D != ""){

                        if(r40==""){
                            r40 = parseInt($scope.additionalChargeList1[i].r40D);
                        }else{
                            r40 += parseInt($scope.additionalChargeList1[i].r40D);
                        }
                    }

                    
                }
                if(r40>discharge){
                    $scope.additionalChargeList1[index].r40D = null;
                    logger.logError("Qty should not increase than FLS.");
                    
                }
            }else{
                $scope.additionalChargeList1[index].r40D = null;
                logger.logError("Qty should not increase than FLS."); 
            }
              
         }
        
        
        $scope.checkoog20D = function(index,value){
            var value = parseInt(value);
            if($scope.dischargeList.length>0){
                /*if(value<=$scope.dischargeList[0].oog20){
                    
                }else{
                    $scope.additionalChargeList1[index].oog20D = null;
                    logger.logError("Qty should not increase than FLS.");    
                }*/
                var discharge = $scope.dischargeList[0].oog20;
                var oog20 = ""; 
                for(i=0;i<$scope.additionalChargeList1.length;i++){
                    if($scope.additionalChargeList1[i].oog20D != null && $scope.additionalChargeList1[i].oog20D != ""){

                        if(oog20==""){
                            oog20 = parseInt($scope.additionalChargeList1[i].oog20D);
                        }else{
                            oog20 += parseInt($scope.additionalChargeList1[i].oog20D);
                        }
                    }

                }
                if(oog20>discharge){
                    $scope.additionalChargeList1[index].oog20D = null;
                    logger.logError("Qty should not increase than FLS.");
                    
                }
            }else{
                $scope.additionalChargeList1[index].oog20D = null;
                logger.logError("Qty should not increase than FLS.");   
            }
              
         }
        
        
        $scope.checkoog40D = function(index,value){
            var value = parseInt(value);
            if($scope.dischargeList.length>0){
                /*if(value<=$scope.dischargeList[0].oog40){
                    
                }else{
                    $scope.additionalChargeList1[index].oog40D = null;
                    logger.logError("Qty should not increase than FLS.");    
                } */ 
                var discharge = $scope.dischargeList[0].oog40;
                var oog40 = ""; 
                for(i=0;i<$scope.additionalChargeList1.length;i++){
                    if($scope.additionalChargeList1[i].oog40D != null && $scope.additionalChargeList1[i].oog40D != ""){

                        if(oog40==""){
                            oog40 = parseInt($scope.additionalChargeList1[i].oog40D);
                        }else{
                            oog40 += parseInt($scope.additionalChargeList1[i].oog40D);
                        }
                    }

                    
                }
                if(oog40>discharge){
                    $scope.additionalChargeList1[index].oog40D = null;
                    logger.logError("Qty should not increase than FLS.");
                    
                }
            }else{
                $scope.additionalChargeList1[index].oog40D = null;
                logger.logError("Qty should not increase than FLS.");  
            }
              
         }
        
        
        $scope.checkimco20D = function(index,value){
            var value = parseInt(value);
            if($scope.dischargeList.length>0){
                /*if(value<=$scope.dischargeList[0].imco20){
                    
                }else{
                    $scope.additionalChargeList1[index].imco20D = null;
                    logger.logError("Qty should not increase than FLS.");    
                }*/ 
                var discharge = $scope.dischargeList[0].imco20;
                var imco20 = ""; 
                for(i=0;i<$scope.additionalChargeList1.length;i++){
                    if($scope.additionalChargeList1[i].imco20D != null && $scope.additionalChargeList1[i].imco20D != ""){
                        if(imco20==""){
                            imco20 = parseInt($scope.additionalChargeList1[i].imco20D);
                        }else{
                            imco20 += parseInt($scope.additionalChargeList1[i].imco20D);
                        } 
                    }

                    
                    
                }
                if(imco20>discharge){
                    $scope.additionalChargeList1[index].imco20D = null;
                    logger.logError("Qty should not increase than FLS.");
                    
                }
            }else{
                $scope.additionalChargeList1[index].imco20D = null;
                logger.logError("Qty should not increase than FLS.");  
            }
              
         }
        
        
        $scope.checkimco40D = function(index,value){
            var value = parseInt(value);
            if($scope.dischargeList.length>0){
                /*if(value<=$scope.dischargeList[0].imco40){
                    
                }else{
                    $scope.additionalChargeList1[index].imco40D = null;
                    logger.logError("Qty should not increase than FLS.");    
                } */ 
                var discharge = $scope.dischargeList[0].imco40;
                var imco40 = ""; 
                for(i=0;i<$scope.additionalChargeList1.length;i++){
                    if($scope.additionalChargeList1[i].imco40D != null && $scope.additionalChargeList1[i].imco40D != ""){
                        if(imco40==""){
                            imco40 = parseInt($scope.additionalChargeList1[i].imco40D);
                        }else{
                            imco40 += parseInt($scope.additionalChargeList1[i].imco40D);
                        } 
                    }
                    
                }
                if(imco40>discharge){
                    $scope.additionalChargeList1[index].imco40D = null;
                    logger.logError("Qty should not increase than FLS.");
                    
                }
            }else{
                $scope.additionalChargeList1[index].imco40D = null;
                logger.logError("Qty should not increase than FLS."); 
            }
              
         }
        
        
        $scope.checkflexi20D = function(index,value){
            var value = parseInt(value);
            if($scope.dischargeList.length>0){
                /*if(value<=$scope.dischargeList[0].flexi20){
                    
                }else{
                    $scope.additionalChargeList1[index].flexi20D = null;
                    logger.logError("Qty should not increase than FLS.");    
                }*/
                var discharge = $scope.dischargeList[0].flexi20;
                var flexi20 = ""; 
                for(i=0;i<$scope.additionalChargeList1.length;i++){
                    if($scope.additionalChargeList1[i].flexi20D != null && $scope.additionalChargeList1[i].flexi20D != ""){
                        if(flexi20==""){
                            flexi20 = parseInt($scope.additionalChargeList1[i].flexi20D);
                        }else{
                            flexi20 += parseInt($scope.additionalChargeList1[i].flexi20D);
                        } 
                    }
                   
                }
                if(flexi20>discharge){
                    $scope.additionalChargeList1[index].flexi20D = null;
                    logger.logError("Qty should not increase than FLS.");
                    
                }
            }else{
                $scope.additionalChargeList1[index].flexi20D = null;
                logger.logError("Qty should not increase than FLS.");
            }
              
         }
        
        
        $scope.checkflexi40D = function(index,value){
            var value = parseInt(value);
            if($scope.dischargeList.length>0){
                /*if(value<=$scope.dischargeList[0].flexi40){
                    
                }else{
                    $scope.additionalChargeList1[index].flexi40D = null;
                    logger.logError("Qty should not increase than FLS.");    
                }*/
                var discharge = $scope.dischargeList[0].flexi40;
                var flexi40 = ""; 
                for(i=0;i<$scope.additionalChargeList1.length;i++){
                    if($scope.additionalChargeList1[i].flexi40D != null && $scope.additionalChargeList1[i].flexi40D != ""){
                        if(flexi40==""){
                            flexi40 = parseInt($scope.additionalChargeList1[i].flexi40D);
                        }else{
                            flexi40 += parseInt($scope.additionalChargeList1[i].flexi40D);
                        }
                    }
                    
                }
                if(flexi40>discharge){
                    $scope.additionalChargeList1[index].flexi40D = null;
                    logger.logError("Qty should not increase than FLS.");
                    
                }
            }else{
                $scope.additionalChargeList1[index].flexi40D = null;
                logger.logError("Qty should not increase than FLS."); 
            }
              
         }
        
        
        $scope.di20D = function(index,value){
            var value = parseInt(value);
            if($scope.dischargeList.length>0){
                /*if(value<=$scope.dischargeList[0].di20){
                    
                }else{
                    $scope.additionalChargeList1[index].di20D = null;
                    logger.logError("Qty should not increase than FLS.");    
                }*/
                var discharge = $scope.dischargeList[0].di20;
                var di20 = ""; 
                for(i=0;i<$scope.additionalChargeList1.length;i++){
                    if($scope.additionalChargeList1[i].di20D != null && $scope.additionalChargeList1[i].di20D != ""){

                        if(di20==""){
                            di20 = parseInt($scope.additionalChargeList1[i].di20D);
                        }else{
                            di20 += parseInt($scope.additionalChargeList1[i].di20D);
                        }
                        
                    }

                }
                if(di20>discharge){
                    $scope.additionalChargeList1[index].di20D = null;
                    logger.logError("Qty should not increase than FLS.");
                    
                }
            }else{
                $scope.additionalChargeList1[index].di20D = null;
                logger.logError("Qty should not increase than FLS.");  
            }
              
         }
        
        
        $scope.checkdi40D = function(index,value){
            var value = parseInt(value);
            if($scope.dischargeList.length>0){
                /*if(value<=$scope.dischargeList[0].di40){
                    
                }else{
                    $scope.additionalChargeList1[index].di40D = null;
                    logger.logError("Qty should not increase than FLS.");    
                }*/ 
                var discharge = $scope.dischargeList[0].di40;
                var di40 = ""; 
                for(i=0;i<$scope.additionalChargeList1.length;i++){
                    if($scope.additionalChargeList1[i].di40D != null && $scope.additionalChargeList1[i].di40D != ""){

                        if(di40==""){
                            di40 = parseInt($scope.additionalChargeList1[i].di40D);
                        }else{
                            di40 += parseInt($scope.additionalChargeList1[i].di40D);
                        } 
                    }

                }
                if(di40>discharge){
                    $scope.additionalChargeList1[index].di40D = null;
                    logger.logError("Qty should not increase than FLS.");
                    
                }
            }else{
                $scope.additionalChargeList1[index].di40D = null;
                logger.logError("Qty should not increase than FLS.");
            }
              
         }
        
        $scope.$watchCollection('[additionalCharge.voyageNo, additionalCharge.portCode]', function(newVal,oldVal) {

            
            if (newVal != '' && newVal != undefined ){
               
                
                $http.post('app/additionalChargeDA/loadList', $scope.additionalCharge).success(function(datas) {
                    console.log(datas);
                        $scope.loadList = datas;
                    
                }).error(function(data) {

                });
                
               
            }
          
        });
        
        
        
        
        $scope.$watchCollection('[additionalCharge.voyageNo, additionalCharge.portCode]', function(newVal,oldVal) {
            
            if (newVal != '' && newVal != undefined ){
               
                $http.post('app/additionalChargeDA/dischargeList', $scope.additionalCharge).success(function(datas) {
                    console.log(datas);
                        $scope.dischargeList = datas;
                    
                }).error(function(data) {

                });
                
               
            }
          
        });
        
        
 
 //   $scope.additionalCharge.credittables.push($scope.additionalChargeList);

  
    
    $scope.reset = function() {

                $scope.additionalCharge.costType = '';
                $scope.additionalCharge.disbursemnetCode = '';
                $scope.additionalCharge.disdisbursemnetDate = '';
                $scope.additionalCharge.companyCode = '';
                $scope.additionalCharge.companyName = '';
                $scope.additionalCharge.supplierName = '';
                $scope.additionalCharge.supplierCode = '';
                $scope.additionalCharge.vesselName = '';
                $scope.additionalCharge.vesselCode = '';
                $scope.additionalCharge.month = 0;
                $scope.additionalCharge.year = 0;
                $scope.additionalCharge.voyageNo = '';
                $scope.additionalCharge.disbursementMode = 'F';
                $scope.additionalCharge.portName = '';
                $scope.additionalCharge.portCode = '';
                $scope.additionalCharge.portSequence = 0;
                $scope.additionalCharge.agentName = '';
                $scope.additionalCharge.slotAccName = '';
                $scope.additionalCharge.slotAccCode = 'BA1000';
                $scope.additionalCharge.partyInvoiceNo = '';
                $scope.additionalCharge.partyInvoiceDate = '';
                $scope.additionalCharge.purchaseNo = '';
                $scope.additionalCharge.dueDate = '';
                $scope.additionalCharge.currencyCode = '';
                $scope.additionalCharge.currencyName = '';
                $scope.additionalCharge.exchangeRate = 0.0;
                $scope.additionalCharge.amountLocal = 0.0;
                $scope.additionalCharge.amountUsd = 0.0;
                $scope.additionalCharge.description = '';
                $scope.additionalCharge.arrivalDate = '';
                $scope.additionalCharge.sailedDate = '';
                $scope.additionalCharge.grt =0;
                $scope.additionalCharge.nrt = 0;
                $scope.additionalCharge.status = '';
                $scope.additionalCharge.submit='';
                $scope.additionalCharge.createdBy = '';
                $scope.additionalCharge.submittedBy = '';
                $scope.additionalCharge.containerList = [];
                $scope.additionalCharge.credittables = [];
                $scope.additionalCharge.operationtables = [];

                $scope.additionalCharge.delDtlIds= [];
                $scope.additionalCharge.totalLocalAmount = 0.0;
                $scope.additionalCharge.totalUsdAmount = 0.0;
                $scope.additionalCharge.grandTotalLocalAmount= 0.0;
                $scope.additionalCharge.grandTotalUsdAmount = 0.0;
                $scope.additionalCharge.outBoundLaden = 0;
                $scope.additionalCharge.outBoundEmpty = 0;
                $scope.additionalCharge.inBoundLaden = 0;
                $scope.additionalCharge.inBoundEmpty = 0;
                $scope.additionalCharge.outBoundLaden40 = 0;
                $scope.additionalCharge.outBoundEmpty40 = 0;
                $scope.additionalCharge.inBoundLaden40 = 0;
                $scope.additionalCharge.inBoundEmpty40 = 0;
                $scope.additionalCharge.indiaPort = false;
                $scope.additionalCharge.status ='';
                $scope.files = [];
                $scope.additionalCharge.message = '';

    }

    
  
  
    $http.get('app/agencyTariffDetails/vessel').success(function(datas) {
        $scope.vesselList = datas.lAgencyTariffDetailBean;
      //  $scope.defaultvesselList = datas.lPortTariffBean;
        $scope.tab = 0;
    }).error(function(data) {

    });
    
    $scope.voyageList=[]
    $scope.$watch('additionalCharge.vesselCode', function(newValue, oldValue) {
        var tempvoyagelist = [];
        if (newValue != '' && newValue != undefined) {
            $http.get('app/commonUtility/voyageList?vesselCode='+newValue).success(function(datas) {
                console.log(datas);
                $scope.voyageList = datas;
            }).error(function(data) {

            });
        }

    });
    $scope.$watch('additionalCharge.voyageNo', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $scope.portList1 = [];
            $http.post('app/agencyTariffDetails/port', newValue).success(function(datas) {
                datas.lAgencyTariffDetailBean;
                for(i=0;i<datas.lAgencyTariffDetailBean.length;i++){
                  if(datas.lAgencyTariffDetailBean[i].portCode=='KRPUS' || datas.lAgencyTariffDetailBean[i].portCode=='KRKAN'){
                      $scope.portList1.push(datas.lAgencyTariffDetailBean[i]); 
                      $scope.portList = $scope.portList1
                  }  
                }
            }).error(function(data) {

            });
            $scope.vessel = newValue.vessel;
            $scope.additionalCharge.port = '';

        } 
    });
    
    $scope.save = function(list){
        if($scope.additionalCharge.vesselCode != '' && $scope.additionalCharge.vesselCode != null && $scope.additionalCharge.vesselCode != undefined){
           if($scope.additionalCharge.voyageNo != '' && $scope.additionalCharge.voyageNo != null && $scope.additionalCharge.voyageNo != undefined){
             if($scope.additionalCharge.portCode != '' && $scope.additionalCharge.portCode != null && $scope.additionalCharge.portCode != undefined){
                if($scope.additionalCharge.costType != '' && $scope.additionalCharge.costType != null && $scope.additionalCharge.costType != undefined){
                    $scope.save1(list)
                }else{
                    logger.logError("Please Select CostType..!");    
                } 
             }else{
                 logger.logError("Please Select Port..!");   
             }  
           }else{
               logger.logError("Please Select Voyage..!");  
           } 
        }else{
            logger.logError("Please Select Vessel..!");  
        }
    }
    
    $scope.save1 = function(list) {
        console.log("save");
        $scope.checkNull();
        $scope.checkNull1();
        var obj={
                bean:$scope.additionalCharge,
                credittables: $scope.additionalChargeList,
                operationtables: $scope.additionalChargeList1
        }; 
        
        $http.post('app/additionalChargeDA/save', obj).success(function(data) {
        console.log(data);
         if(data.success==true){
             logger.logSuccess("Saved Succesfully!");
             $state.go('app.operations.additionalCharge')
             
         }else{
             logger.logError("Not Saved !");  
         }          
        
    });
 
    };
    
    $scope.checkNull = function(){
        for(var i=0;i < $scope.additionalChargeList.length;i++){
           if( $scope.additionalChargeList[i].m20 == "" || $scope.additionalChargeList[i].m20 == null ){
               $scope.additionalChargeList[i].m20 = 0;
           }
           if( $scope.additionalChargeList[i].m40 == "" || $scope.additionalChargeList[i].m40 == null ){
               $scope.additionalChargeList[i].m40 = 0;
           }
           if( $scope.additionalChargeList[i].m45 == "" || $scope.additionalChargeList[i].m45 == null ){
               $scope.additionalChargeList[i].m45 = 0;
           }
           if( $scope.additionalChargeList[i].d20 == "" || $scope.additionalChargeList[i].d20 == null ){
               $scope.additionalChargeList[i].d20 = 0;
           }
           if( $scope.additionalChargeList[i].d40 == "" || $scope.additionalChargeList[i].d40 == null ){
               $scope.additionalChargeList[i].d40 = 0;
           }
           if( $scope.additionalChargeList[i].d45 == "" || $scope.additionalChargeList[i].d45 == null ){
               $scope.additionalChargeList[i].d45 = 0;
           }
           if( $scope.additionalChargeList[i].r20 == "" || $scope.additionalChargeList[i].r20 == null ){
               $scope.additionalChargeList[i].r20 = 0;
           }
           if( $scope.additionalChargeList[i].r40 == "" || $scope.additionalChargeList[i].r40 == null ){
               $scope.additionalChargeList[i].r40 = 0;
           }
           if( $scope.additionalChargeList[i].oog20 == "" || $scope.additionalChargeList[i].oog20 == null ){
               $scope.additionalChargeList[i].oog20 = 0;
           }
           if( $scope.additionalChargeList[i].oog40 == "" || $scope.additionalChargeList[i].oog40 == null ){
               $scope.additionalChargeList[i].oog40 = 0;
           }
           if( $scope.additionalChargeList[i].imco20 == "" || $scope.additionalChargeList[i].imco20 == null ){
               $scope.additionalChargeList[i].imco20 = 0;
           }
           if( $scope.additionalChargeList[i].imco40 == "" || $scope.additionalChargeList[i].imco40 == null ){
               $scope.additionalChargeList[i].imco40 = 0;
           }
           if( $scope.additionalChargeList[i].flexi20 == "" || $scope.additionalChargeList[i].flexi20 == null ){
               $scope.additionalChargeList[i].flexi20 = 0;
           }
           if( $scope.additionalChargeList[i].flexi40 == "" || $scope.additionalChargeList[i].flexi40 == null ){
               $scope.additionalChargeList[i].flexi40 = 0;
           }
           if( $scope.additionalChargeList[i].di20 == "" || $scope.additionalChargeList[i].di20 == null ){
               $scope.additionalChargeList[i].di20 = 0;
           }
           if( $scope.additionalChargeList[i].di40 == "" || $scope.additionalChargeList[i].di40 == null ){
               $scope.additionalChargeList[i].di40 = 0;
           }
          
            
        }
    }
    
    
    $scope.checkNull1 = function(){
        for(var i=0;i < $scope.additionalChargeList1.length;i++){
           if( $scope.additionalChargeList1[i].m20D == "" || $scope.additionalChargeList1[i].m20D == null ){
               $scope.additionalChargeList1[i].m20D = 0;
           }
           if( $scope.additionalChargeList1[i].m40D == "" || $scope.additionalChargeList1[i].m40D == null ){
               $scope.additionalChargeList1[i].m40D = 0;
           }
           if( $scope.additionalChargeList1[i].m45D == "" || $scope.additionalChargeList1[i].m45D == null ){
               $scope.additionalChargeList1[i].m45D = 0;
           }
           if( $scope.additionalChargeList1[i].d20D == "" || $scope.additionalChargeList1[i].d20D == null ){
               $scope.additionalChargeList1[i].d20D = 0;
           }
           if( $scope.additionalChargeList1[i].d40D == "" || $scope.additionalChargeList1[i].d40D == null ){
               $scope.additionalChargeList1[i].d40D = 0;
           }
           if( $scope.additionalChargeList1[i].d45D == "" || $scope.additionalChargeList1[i].d45D == null ){
               $scope.additionalChargeList1[i].d45D = 0;
           }
           if( $scope.additionalChargeList1[i].r20D == "" || $scope.additionalChargeList1[i].r20D == null ){
               $scope.additionalChargeList1[i].r20D = 0;
           }
           if( $scope.additionalChargeList1[i].r40D == "" || $scope.additionalChargeList1[i].r40D == null ){
               $scope.additionalChargeList1[i].r40D = 0;
           }
           if( $scope.additionalChargeList1[i].oog20D == "" || $scope.additionalChargeList1[i].oog20D == null ){
               $scope.additionalChargeList1[i].oog20D = 0;
           }
           if( $scope.additionalChargeList1[i].oog40D == "" || $scope.additionalChargeList1[i].oog40D == null ){
               $scope.additionalChargeList1[i].oog40D = 0;
           }
           if( $scope.additionalChargeList1[i].imco20D == "" || $scope.additionalChargeList1[i].imco20D == null ){
               $scope.additionalChargeList1[i].imco20D = 0;
           }
           if( $scope.additionalChargeList1[i].imco40D == "" || $scope.additionalChargeList1[i].imco40D == null ){
               $scope.additionalChargeList1[i].imco40D = 0;
           }
           if( $scope.additionalChargeList1[i].flexi20D == "" || $scope.additionalChargeList1[i].flexi20D == null ){
               $scope.additionalChargeList1[i].flexi20D = 0;
           }
           if( $scope.additionalChargeList1[i].flexi40D == "" || $scope.additionalChargeList1[i].flexi40D == null ){
               $scope.additionalChargeList1[i].flexi40D = 0;
           }
           if( $scope.additionalChargeList1[i].di20D == "" || $scope.additionalChargeList1[i].di20D == null ){
               $scope.additionalChargeList1[i].di20D = 0;
           }
           if( $scope.additionalChargeList1[i].di40D == "" || $scope.additionalChargeList1[i].di40D == null ){
               $scope.additionalChargeList1[i].di40D = 0;
           }
          
            
        }
    }
    
    
        

        if ($stateParams.acId == undefined || $stateParams.acId == null || $stateParams.acId == "") {

            $stateParams.acId = $location.search().disbursementAcctCode
        }

        if ($stateParams.isedit == undefined || $stateParams.isedit == null || $stateParams.isedit == "") {

            $stateParams.isedit = $location.search().isedit
        }
        if ($stateParams.isview == undefined || $stateParams.isview == null || $stateParams.isview == "") {

            $stateParams.isview = $location.search().isview
        }
       
       /* if ($stateParams.isedit == 'true') {

            $http.post('app/additionalChargeDA/edit', $stateParams.acId).success(function(data) {
                console.log("edit********************************8");
                console.log(data);
                
                $scope.additionalCharge = data;
                
                $scope.additionalChargeList = data.credittables;
                
            }).error(function(data) {
            });

        }
    
        if ($stateParams.isview == 'true') {

            $http.post('app/additionalChargeDA/edit', $stateParams.acId).success(function(data) {
                console.log("edit********************************8");
                console.log(data);
                
                $scope.additionalCharge = data;
                
                $scope.additionalChargeList = data.credittables;
                
            }).error(function(data) {
            });

        }*/
        
        /*$scope.submit = function() {
            
            $scope.additionalCharge.acId = $stateParams.acId;
            
            $('#savebt,#updatebt').attr('disabled', true);

            console.log("update");
            $scope.checkNull();
            var obj={
                    bean: $scope.additionalCharge,
                    credittables: $scope.additionalChargeList            };
            
            $http.post('app/additionalChargeDA/update', obj).success(function(data) {
            console.log(data);
             if(data.success==true){
                 logger.logSuccess("Updated Succesfully!");
                 $state.go('app.finance.transaction.disbursementaccounting.additionalCharge')
                 
             }else{
                 logger.logError("Not Updated...!");  
             }          
            
        });
     
        
            
            

        };*/
    


 
});

app.controller('additionalChargeEditCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal,
        utilsService, $filter, sharedProperties, $state, $stateParams, validationService, toaster, $window,$controller,$injector) {   
    $scope.additionalCharge = {
       
            acId : '',
        costType : '',
        vesselName : '',
        vesselCode : '',
        month : 0,
        year : 0,
        voyageNo : '',
        disbursementMode : 'F',
        portName : '',
        portCode : '',
        portSequence : 0,
        agentName : '',
        slotAccName : '',
        slotAccCode : 'BA1000',
        partyInvoiceNo : '',
        partyInvoiceDate : '',
        purchaseNo : '',
        dueDate : '',
        currencyCode : '',
        currencyName : '',
        exchangeRate : 0.0,
        amountLocal : 0.0,
        amountUsd : 0.0,
        description : '',
        arrivalDate : '',
        sailedDate : '',
        grt : 0,
        nrt : 0,
        status : '',
        submit:'',
        createdBy : '',
        submittedBy : '',
        monthOfYear : '',
        containerList : [],
        credittables : [],
        operationtables : [],

        delDtlIds : [],
        totalLocalAmount : 0.0,
        totalUsdAmount : 0.0,
        grandTotalLocalAmount : 0.0,
        grandTotalUsdAmount : 0.0,
        outBoundLaden : 0,
        outBoundEmpty : 0,
        inBoundLaden : 0,
        inBoundEmpty : 0,
        outBoundLaden40 : 0,
        outBoundEmpty40 : 0,
        inBoundLaden40 : 0,
        inBoundEmpty40 : 0,
        indiaPort : false,
        status :'',
        files : [],
        message : ''

    };
    $scope.serviceTaxPerc = 14.0;
    $scope.swachhBharatTaxPerc = 0.5;
    $scope.krishiKalyanTaxPerc = 0.5;
    $scope.iGSTPerc = 18.0;
    $scope.sGSTPerc = 9.0;
    $scope.cGSTPerc = 9.0;
    $scope.isEdit = $stateParams.isedit;
    $scope.isBoxCommision = false;
    $scope.tempDropDownObj = {};
    $scope.chareList = [];
    $scope.fromCurrency = 0;
    $scope.toCurrency = 0;
    $scope.editSupplierCode = "";
   
    
    
$scope.costTypeList=[
        
        { id: 'Tally', text: 'Tally' },
        { id: 'Lashing', text: 'Lashing' }
      
  ]


    $scope.cancel = function() {
    $state.go('app.operations.additionalCharge')
};
 
    /// Tally Charges list
        $scope.additionalChargeList =[]
        $scope.additionalChargeList1 =[]
        
        /*$http.post('app/additionalChargeDA/additionalCharge', $scope.additionalCharge).success(function(data) {
            console.log(data);
                       
            $scope.additionalChargeList = data; 
            
        });*/

//if ($stateParams.isedit == 'false') {
    /*$scope.$watch('additionalCharge.costType', function(newValue, oldValue) {
            if (newValue != '' && newValue != undefined) {
                $scope.additionalCharge.costType = newValue
                $http.post('app/additionalChargeDA/additionalCharge', $scope.additionalCharge).success(function(datas) {
                    console.log(datas);
                        $scope.additionalChargeList = datas;

                    
                }).error(function(data) {

                });
            }  
        
       

    });  */ 
//}

 
 //   $scope.additionalCharge.credittables.push($scope.additionalChargeList);
        
        

        
        $scope.checkm20 = function(index,value){
            var value = parseInt(value);
            if($scope.loadList.length>0){
                /*if(value<=$scope.loadList[0].m20){
                    
                }else{
                    $scope.additionalChargeList[index].m20 = null;
                    logger.logError("Qty should not increase than FLS.");    
                }*/ 
                
                var load = $scope.loadList[0].m20;
                var m20 = ""; 
                for(i=0;i<$scope.additionalChargeList.length;i++){
                    
                    if($scope.additionalChargeList[i].m20 != null && $scope.additionalChargeList[i].m20 != ""){
                        if(m20==""){
                            m20 = parseInt($scope.additionalChargeList[i].m20);
                        }else{
                            m20 += parseInt($scope.additionalChargeList[i].m20);
                        }   
                    }
                    
                    
                }
                if(m20>load){
                    $scope.additionalChargeList[index].m20 = null;
                    logger.logError("Qty should not increase than FLS.");
                    
                    
                }
            }else{
                $scope.additionalChargeList[index].m20 = null;
                logger.logError("Qty should not increase than FLS."); 
            }
              
         }
        
        
        $scope.checkm40 = function(index,value){
            var value = parseInt(value);
            if($scope.loadList.length>0){
                /*if(value<=$scope.loadList[0].m40){
                    
                }else{
                    $scope.additionalChargeList[index].m40 = null;
                    logger.logError("Qty should not increase than FLS.");    
                }*/ 
                
                var load = $scope.loadList[0].m40;
                var m40 = ""; 
                for(i=0;i<$scope.additionalChargeList.length;i++){
                    if($scope.additionalChargeList[i].m40 != null && $scope.additionalChargeList[i].m40 != ""){
                        if(m40==""){
                            m40 = parseInt($scope.additionalChargeList[i].m40);
                        }else{
                            m40 += parseInt($scope.additionalChargeList[i].m40);
                        }  
                    }

                }
                if(m40>load){
                    $scope.additionalChargeList[index].m40 = null;
                    logger.logError("Qty should not increase than FLS.");
                    
                    
                }
            }else{
                $scope.additionalChargeList[index].m40 = null;
                logger.logError("Qty should not increase than FLS."); 
            }
              
         }
        
        $scope.checkm45 = function(index,value){
            var value = parseInt(value);
            if($scope.loadList.length>0){
                /*if(value<=$scope.loadList[0].m45){
                    
                }else{
                    $scope.additionalChargeList[index].m45 = null;
                    logger.logError("Qty should not increase than FLS.");    
                }*/ 
                var load = $scope.loadList[0].m45;
                var m45 = ""; 
                for(i=0;i<$scope.additionalChargeList.length;i++){
                    if($scope.additionalChargeList[i].m45 != null && $scope.additionalChargeList[i].m45 != ""){
                        if(m45==""){
                            m45 = parseInt($scope.additionalChargeList[i].m45);
                        }else{
                            m45 += parseInt($scope.additionalChargeList[i].m45);
                        }  
                    }

                }
                if(m45>load){
                    $scope.additionalChargeList[index].m45 = null;
                    logger.logError("Qty should not increase than FLS.");
                    
                }
            }else{
                $scope.additionalChargeList[index].m45 = null;
                logger.logError("Qty should not increase than FLS.");  
            }
              
         }
        
        
        $scope.checkd20 = function(index,value){
            var value = parseInt(value);
            if($scope.loadList.length>0){
                /*if(value<=$scope.loadList[0].d20){
                    
                }else{
                    $scope.additionalChargeList[index].d20 = null;
                    logger.logError("Qty should not increase than FLS.");    
                } */
                var load = $scope.loadList[0].d20;
                var d20 = ""; 
                for(i=0;i<$scope.additionalChargeList.length;i++){
                    if($scope.additionalChargeList[i].d20 != null && $scope.additionalChargeList[i].d20 != ""){
                        if(d20==""){
                            d20 = parseInt($scope.additionalChargeList[i].d20);
                        }else{
                            d20 += parseInt($scope.additionalChargeList[i].d20);
                        }  
                    }

                }
                if(d20>load){
                    $scope.additionalChargeList[index].d20 = null;
                    logger.logError("Qty should not increase than FLS.");
                    
                }
            }else{
                $scope.additionalChargeList[index].d20 = null;
                logger.logError("Qty should not increase than FLS.");  
            }
              
         }
        
        
        $scope.checkd40 = function(index,value){
            var value = parseInt(value);
            if($scope.loadList.length>0){
                /*if(value<=$scope.loadList[0].d40){
                    
                }else{
                    $scope.additionalChargeList[index].d40 = null;
                    logger.logError("Qty should not increase than FLS.");    
                }*/ 
                
                var load = $scope.loadList[0].d40;
                var d40 = ""; 
                for(i=0;i<$scope.additionalChargeList.length;i++){
                    if($scope.additionalChargeList[i].d40 != null && $scope.additionalChargeList[i].d40 != ""){
                        if(d40==""){
                            d40 = parseInt($scope.additionalChargeList[i].d40);
                        }else{
                            d40 += parseInt($scope.additionalChargeList[i].d40);
                        }   
                    }
                    
                }
                if(d40>load){
                    $scope.additionalChargeList[index].d40 = null;
                    logger.logError("Qty should not increase than FLS.");
                    
                }
            }else{
                $scope.additionalChargeList[index].d40 = null;
                logger.logError("Qty should not increase than FLS."); 
            }
              
         }
        
        $scope.checkd45 = function(index,value){
            var value = parseInt(value);
            if($scope.loadList.length>0){
                /*if(value<=$scope.loadList[0].d45){
                    
                }else{
                    $scope.additionalChargeList[index].d45 = null;
                    logger.logError("Qty should not increase than FLS.");    
                }*/
                var load = $scope.loadList[0].d45;
                var d45 = ""; 
                for(i=0;i<$scope.additionalChargeList.length;i++){
                    if($scope.additionalChargeList[i].d45 != null && $scope.additionalChargeList[i].d45 != ""){

                        if(d45==""){
                            d45 = parseInt($scope.additionalChargeList[i].d45);
                        }else{
                            d45 += parseInt($scope.additionalChargeList[i].d45);
                        }
                            
                    }

                }
                if(d45>load){
                    $scope.additionalChargeList[index].d45 = null;
                    logger.logError("Qty should not increase than FLS.");
                    
                }
            }else{
                $scope.additionalChargeList[index].d45 = null;
                logger.logError("Qty should not increase than FLS."); 
            }
              
         }
        
        
        $scope.checkr20 = function(index,value){
            var value = parseInt(value);
            if($scope.loadList.length>0){
                /*if(value<=$scope.loadList[0].r20){
                    
                }else{
                    $scope.additionalChargeList[index].r20 = null;
                    logger.logError("Qty should not increase than FLS.");    
                } */
                var load = $scope.loadList[0].r20;
                var r20 = ""; 
                for(i=0;i<$scope.additionalChargeList.length;i++){
                    if($scope.additionalChargeList[i].r20 != null && $scope.additionalChargeList[i].r20 != ""){

                        if(r20==""){
                            r20 = parseInt($scope.additionalChargeList[i].r20);
                        }else{
                            r20 += parseInt($scope.additionalChargeList[i].r20);
                        }   
                    }
                    
                }
                if(r20>load){
                    $scope.additionalChargeList[index].r20 = null;
                    logger.logError("Qty should not increase than FLS.");
                    
                }
            }else{
                $scope.additionalChargeList[index].r20 = null;
                logger.logError("Qty should not increase than FLS.");  
            }
              
         }
        
        
        $scope.checkr40 = function(index,value){
            var value = parseInt(value);
            if($scope.loadList.length>0){
                /*if(value<=$scope.loadList[0].r40){
                    
                }else{
                    $scope.additionalChargeList[index].r40 = null;
                    logger.logError("Qty should not increase than FLS.");    
                }*/ 
                var load = $scope.loadList[0].r40;
                var r40 = ""; 
                for(i=0;i<$scope.additionalChargeList.length;i++){
                    if($scope.additionalChargeList[i].r40 != null && $scope.additionalChargeList[i].r40 != ""){

                        if(r40==""){
                            r40 = parseInt($scope.additionalChargeList[i].r40);
                        }else{
                            r40 += parseInt($scope.additionalChargeList[i].r40);
                        }
                          
                    }
 
                }
                if(r40>load){
                    $scope.additionalChargeList[index].r40 = null;
                    logger.logError("Qty should not increase than FLS.");
                    
                }
            }else{
                $scope.additionalChargeList[index].r40 = null;
                logger.logError("Qty should not increase than FLS."); 
            }
              
         }
        
        
        $scope.checkoog20 = function(index,value){
            var value = parseInt(value);
            if($scope.loadList.length>0){
                /*if(value<=$scope.loadList[0].oog20){
                    
                }else{
                    $scope.additionalChargeList[index].oog20 = null;
                    logger.logError("Qty should not increase than FLS.");    
                }*/ 
                var load = $scope.loadList[0].oog20;
                var oog20 = ""; 
                for(i=0;i<$scope.additionalChargeList.length;i++){
                    if($scope.additionalChargeList[i].oog20 != null && $scope.additionalChargeList[i].oog20 != ""){

                        if(oog20==""){
                            oog20 = parseInt($scope.additionalChargeList[i].oog20);
                        }else{
                            oog20 += parseInt($scope.additionalChargeList[i].oog20);
                        }
                           
                    }

                }
                if(oog20>load){
                    $scope.additionalChargeList[index].oog20 = null;
                    logger.logError("Qty should not increase than FLS.");
                    
                }
            }else{
                $scope.additionalChargeList[index].oog20 = null;
                logger.logError("Qty should not increase than FLS.");   
            }
              
         }
        
        
        $scope.checkoog40 = function(index,value){
            var value = parseInt(value);
            if($scope.loadList.length>0){
                /*if(value<=$scope.loadList[0].oog40){
                    
                }else{
                    $scope.additionalChargeList[index].oog40 = null;
                    logger.logError("Qty should not increase than FLS.");    
                }*/ 
                var load = $scope.loadList[0].oog40;
                var oog40 = ""; 
                for(i=0;i<$scope.additionalChargeList.length;i++){
                    if($scope.additionalChargeList[i].oog40 != null && $scope.additionalChargeList[i].oog40 != ""){

                        if(oog40==""){
                            oog40 = parseInt($scope.additionalChargeList[i].oog40);
                        }else{
                            oog40 += parseInt($scope.additionalChargeList[i].oog40);
                        }
                         
                    }
  
                }
                if(oog40>load){
                    $scope.additionalChargeList[index].oog40 = null;
                    logger.logError("Qty should not increase than FLS.");
                    
                }
            }else{
                $scope.additionalChargeList[index].oog40 = null;
                logger.logError("Qty should not increase than FLS.");  
            }
              
         }
        
        
        $scope.checkimco20 = function(index,value){
            var value = parseInt(value);
            if($scope.loadList.length>0){
                /*if(value<=$scope.loadList[0].imco20){
                    
                }else{
                    $scope.additionalChargeList[index].imco20 = null;
                    logger.logError("Qty should not increase than FLS.");    
                }*/ 
                var load = $scope.loadList[0].imco20;
                var imco20 = ""; 
                for(i=0;i<$scope.additionalChargeList.length;i++){
                    if($scope.additionalChargeList[i].imco20 != null && $scope.additionalChargeList[i].imco20 != ""){

                        if(imco20==""){
                            imco20 = parseInt($scope.additionalChargeList[i].imco20);
                        }else{
                            imco20 += parseInt($scope.additionalChargeList[i].imco20);
                        }
                          
                    }

                }
                if(imco20>load){
                    $scope.additionalChargeList[index].imco20 = null;
                    logger.logError("Qty should not increase than FLS.");
                    
                }
            }else{
                $scope.additionalChargeList[index].imco20 = null;
                logger.logError("Qty should not increase than FLS.");  
            }
              
         }
        
        
        $scope.checkimco40 = function(index,value){
            var value = parseInt(value);
            if($scope.loadList.length>0){
                /*if(value<=$scope.loadList[0].imco40){
                    
                }else{
                    $scope.additionalChargeList[index].imco40 = null;
                    logger.logError("Qty should not increase than FLS.");    
                }*/ 
                var load = $scope.loadList[0].imco40;
                var imco40 = ""; 
                for(i=0;i<$scope.additionalChargeList.length;i++){
                    if($scope.additionalChargeList[i].imco40 != null && $scope.additionalChargeList[i].imco40 != ""){

                        if(imco40==""){
                            imco40 = parseInt($scope.additionalChargeList[i].imco40);
                        }else{
                            imco40 += parseInt($scope.additionalChargeList[i].imco40);
                        }
                         
                    }

                }
                if(imco40>load){
                    $scope.additionalChargeList[index].imco40 = null;
                    logger.logError("Qty should not increase than FLS.");
                    
                }
            }else{
                $scope.additionalChargeList[index].imco40 = null;
                logger.logError("Qty should not increase than FLS."); 
            }
              
         }
        
        
        $scope.checkflexi20 = function(index,value){
            var value = parseInt(value);
            if($scope.loadList.length>0){
                /*if(value<=$scope.loadList[0].flexi20){
                    
                }else{
                    $scope.additionalChargeList[index].flexi20 = null;
                    logger.logError("Qty should not increase than FLS.");    
                }*/
                var load = $scope.loadList[0].flexi20;
                var flexi20 = ""; 
                for(i=0;i<$scope.additionalChargeList.length;i++){
                    if($scope.additionalChargeList[i].flexi20 != null && $scope.additionalChargeList[i].flexi20 != ""){

                        if(flexi20==""){
                            flexi20 = parseInt($scope.additionalChargeList[i].flexi20);
                        }else{
                            flexi20 += parseInt($scope.additionalChargeList[i].flexi20);
                        }
                        
                    }
 
                }
                if(flexi20>load){
                    $scope.additionalChargeList[index].flexi20 = null;
                    logger.logError("Qty should not increase than FLS.");
                    
                }
            }else{
                $scope.additionalChargeList[index].flexi20 = null;
                logger.logError("Qty should not increase than FLS.");
            }
              
         }
        
        
        $scope.checkflexi40 = function(index,value){
            var value = parseInt(value);
            if($scope.loadList.length>0){
                /*if(value<=$scope.loadList[0].flexi40){
                    
                }else{
                    $scope.additionalChargeList[index].flexi40 = null;
                    logger.logError("Qty should not increase than FLS.");    
                }*/
                var load = $scope.loadList[0].flexi40;
                var flexi40 = ""; 
                for(i=0;i<$scope.additionalChargeList.length;i++){
                    if($scope.additionalChargeList[i].flexi40 != null && $scope.additionalChargeList[i].flexi40 != ""){

                        if(flexi40==""){
                            flexi40 = parseInt($scope.additionalChargeList[i].flexi40);
                        }else{
                            flexi40 += parseInt($scope.additionalChargeList[i].flexi40);
                        }
                      
                    }
  
                }
                if(flexi40>load){
                    $scope.additionalChargeList[index].flexi40 = null;
                    logger.logError("Qty should not increase than FLS.");
                    
                }
            }else{
                $scope.additionalChargeList[index].flexi40 = null;
                logger.logError("Qty should not increase than FLS."); 
            }
              
         }
        
        
        $scope.checkdi20 = function(index,value){
            var value = parseInt(value);
            if($scope.loadList.length>0){
                /*if(value<=$scope.loadList[0].di20){
                    
                }else{
                    $scope.additionalChargeList[index].di20 = null;
                    logger.logError("Qty should not increase than FLS.");    
                }*/
                var load = $scope.loadList[0].di20;
                var di20 = ""; 
                for(i=0;i<$scope.additionalChargeList.length;i++){
                    if($scope.additionalChargeList[i].di20 != null && $scope.additionalChargeList[i].di20 != ""){

                        if(di20==""){
                            di20 = parseInt($scope.additionalChargeList[i].di20);
                        }else{
                            di20 += parseInt($scope.additionalChargeList[i].di20);
                        }
                       
                    }
 
                }
                if(di20>load){
                    $scope.additionalChargeList[index].di20 = null;
                    logger.logError("Qty should not increase than FLS.");
                    
                }
            }else{
                $scope.additionalChargeList[index].di20 = null;
                logger.logError("Qty should not increase than FLS.");  
            }
              
         }
        
        
        $scope.checkdi40 = function(index,value){
            var value = parseInt(value);
            if($scope.loadList.length>0){
                /*if(value<=$scope.loadList[0].di40){
                    
                }else{
                    $scope.additionalChargeList[index].di40 = null;
                    logger.logError("Qty should not increase than FLS.");    
                }*/ 
                var load = $scope.loadList[0].di40;
                var di40 = ""; 
                for(i=0;i<$scope.additionalChargeList.length;i++){
                    if($scope.additionalChargeList[i].di40 != null && $scope.additionalChargeList[i].di40 != ""){

                        if(di40==""){
                            di40 = parseInt($scope.additionalChargeList[i].di40);
                        }else{
                            di40 += parseInt($scope.additionalChargeList[i].di40);
                        }
                         
                    }

                }
                if(di40>load){
                    $scope.additionalChargeList[index].di40 = null;
                    logger.logError("Qty should not increase than FLS.");
                    
                }
            }else{
                $scope.additionalChargeList[index].di40 = null;
                logger.logError("Qty should not increase than FLS.");
            }
              
         }
        
        
        ////// Discharge
        
        
        $scope.checkm20D = function(index,value){
            var value = parseInt(value);
            if($scope.dischargeList.length>0){
                /*if(value<=$scope.dischargeList[0].m20){
                    
                }else{
                    $scope.additionalChargeList1[index].m20D = null;
                    logger.logError("Qty should not increase than FLS.");    
                } */
                var discharge = $scope.dischargeList[0].m20;
                var m20 = ""; 
                for(i=0;i<$scope.additionalChargeList1.length;i++){
                    if($scope.additionalChargeList1[i].m20D != null && $scope.additionalChargeList1[i].m20D != ""){
                        
                        if(m20==""){
                            m20 = parseInt($scope.additionalChargeList1[i].m20D);
                        }else{
                            m20 += parseInt($scope.additionalChargeList1[i].m20D);
                        }
                        
                    }
 
                }
                if(m20>discharge){
                    $scope.additionalChargeList1[index].m20D = null;
                    logger.logError("Qty should not increase than FLS.");
                    
                }
            }else{
                $scope.additionalChargeList1[index].m20D = null;
                logger.logError("Qty should not increase than FLS."); 
            }
              
         }
        
        
        $scope.checkm40D = function(index,value){
            var value = parseInt(value);
            if($scope.dischargeList.length>0){
                /*if(value<=$scope.dischargeList[0].m40){
                    
                }else{
                    $scope.additionalChargeList1[index].m40D = null;
                    logger.logError("Qty should not increase than FLS.");    
                }*/ 
                var discharge = $scope.dischargeList[0].m40;
                var m40 = ""; 
                for(i=0;i<$scope.additionalChargeList1.length;i++){
                    if($scope.additionalChargeList1[i].m40D != null && $scope.additionalChargeList1[i].m40D != ""){

                        if(m40==""){
                            m40 = parseInt($scope.additionalChargeList1[i].m40D);
                        }else{
                            m40 += parseInt($scope.additionalChargeList1[i].m40D);
                        } 
                    }

                }
                if(m40>discharge){
                    $scope.additionalChargeList1[index].m40D = null;
                    logger.logError("Qty should not increase than FLS.");
                    
                }
            }else{
                $scope.additionalChargeList1[index].m40D = null;
                logger.logError("Qty should not increase than FLS."); 
            }
              
         }
        
        $scope.checkm45D = function(index,value){
            var value = parseInt(value);
            if($scope.dischargeList.length>0){
                /*if(value<=$scope.dischargeList[0].m45){
                    
                }else{
                    $scope.additionalChargeList1[index].m45D = null;
                    logger.logError("Qty should not increase than FLS.");    
                }*/ 
                var discharge = $scope.dischargeList[0].m45;
                var m45 = ""; 
                for(i=0;i<$scope.additionalChargeList1.length;i++){
                    if($scope.additionalChargeList1[i].m45D != null && $scope.additionalChargeList1[i].m45D != ""){

                        if(m45==""){
                            m45 = parseInt($scope.additionalChargeList1[i].m45D);
                        }else{
                            m45 += parseInt($scope.additionalChargeList1[i].m45D);
                        } 
                    }
                    
                }
                if(m45>discharge){
                    $scope.additionalChargeList1[index].m45D = null;
                    logger.logError("Qty should not increase than FLS.");
                    
                }
            }else{
                $scope.additionalChargeList1[index].m45D = null;
                logger.logError("Qty should not increase than FLS.");  
            }
              
         }
        
        
        $scope.checkd20D = function(index,value){
            var value = parseInt(value);
            if($scope.dischargeList.length>0){
                /*if(value<=$scope.dischargeList[0].d20){
                    
                }else{
                    $scope.additionalChargeList1[index].d20D = null;
                    logger.logError("Qty should not increase than FLS.");    
                }*/ 
                var discharge = $scope.dischargeList[0].d20;
                var d20 = ""; 
                for(i=0;i<$scope.additionalChargeList1.length;i++){
                    if($scope.additionalChargeList1[i].d20D != null && $scope.additionalChargeList1[i].d20D != ""){

                        if(d20==""){
                            d20 = parseInt($scope.additionalChargeList1[i].d20D);
                        }else{
                            d20 += parseInt($scope.additionalChargeList1[i].d20D);
                        }
                    }
                    
                }
                if(d20>discharge){
                    $scope.additionalChargeList1[index].d20D = null;
                    logger.logError("Qty should not increase than FLS.");
                    
                }
            }else{
                $scope.additionalChargeList1[index].d20D = null;
                logger.logError("Qty should not increase than FLS.");  
            }
              
         }
        
        
        $scope.checkd40D = function(index,value){
            var value = parseInt(value);
            if($scope.dischargeList.length>0){
                /*if(value<=$scope.dischargeList[0].d40){
                    
                }else{
                    $scope.additionalChargeList1[index].d40D = null;
                    logger.logError("Qty should not increase than FLS.");    
                }*/ 
                var discharge = $scope.dischargeList[0].d40;
                var d40 = ""; 
                for(i=0;i<$scope.additionalChargeList1.length;i++){
                    if($scope.additionalChargeList1[i].d40D != null && $scope.additionalChargeList1[i].d40D != ""){

                        if(d40==""){
                            d40 = parseInt($scope.additionalChargeList1[i].d40D);
                        }else{
                            d40 += parseInt($scope.additionalChargeList1[i].d40D);
                        }
                         
                    }

                }
                if(d40>discharge){
                    $scope.additionalChargeList1[index].d40D = null;
                    logger.logError("Qty should not increase than FLS.");
                    
                }
            }else{
                $scope.additionalChargeList1[index].d40D = null;
                logger.logError("Qty should not increase than FLS."); 
            }
              
         }
        
        $scope.checkd45D = function(index,value){
            var value = parseInt(value);
            if($scope.dischargeList.length>0){
                /*if(value<=$scope.dischargeList[0].d45){
                    
                }else{
                    $scope.additionalChargeList1[index].d45D = null;
                    logger.logError("Qty should not increase than FLS.");    
                } */
                var discharge = $scope.dischargeList[0].d45;
                var d45 = ""; 
                for(i=0;i<$scope.additionalChargeList1.length;i++){
                    if($scope.additionalChargeList1[i].d45D != null && $scope.additionalChargeList1[i].d45D != ""){
                        
                        if(d45==""){
                            d45 = parseInt($scope.additionalChargeList1[i].d45D);
                        }else{
                            d45 += parseInt($scope.additionalChargeList1[i].d45D);
                        }
                        
                    }

                   
                }
                if(d45>discharge){
                    $scope.additionalChargeList1[index].d45D = null;
                    logger.logError("Qty should not increase than FLS.");
                    
                }
            }else{
                $scope.additionalChargeList1[index].d45D = null;
                logger.logError("Qty should not increase than FLS."); 
            }
              
         }
        
        
        $scope.checkr20D = function(index,value){
            var value = parseInt(value);
            if($scope.dischargeList.length>0){
                /*if(value<=$scope.dischargeList[0].r20){
                    
                }else{
                    $scope.additionalChargeList1[index].r20D = null;
                    logger.logError("Qty should not increase than FLS.");    
                }*/ 
                var discharge = $scope.dischargeList[0].r20;
                var r20 = ""; 
                for(i=0;i<$scope.additionalChargeList1.length;i++){
                    if($scope.additionalChargeList1[i].r20D != null && $scope.additionalChargeList1[i].r20D != ""){

                        if(r20==""){
                            r20 = parseInt($scope.additionalChargeList1[i].r20D);
                        }else{
                            r20 += parseInt($scope.additionalChargeList1[i].r20D);
                        }
                    }

                    
                }
                if(r20>discharge){
                    $scope.additionalChargeList1[index].r20D = null;
                    logger.logError("Qty should not increase than FLS.");
                    
                }
            }else{
                $scope.additionalChargeList1[index].r20D = null;
                logger.logError("Qty should not increase than FLS.");  
            }
              
         }
        
        
        $scope.checkr40D = function(index,value){
            var value = parseInt(value);
            if($scope.dischargeList.length>0){
                /*if(value<=$scope.dischargeList[0].r40){
                    
                }else{
                    $scope.additionalChargeList1[index].r40D = null;
                    logger.logError("Qty should not increase than FLS.");    
                }*/
                var discharge = $scope.dischargeList[0].r40;
                var r40 = ""; 
                for(i=0;i<$scope.additionalChargeList1.length;i++){
                    if($scope.additionalChargeList1[i].r40D != null && $scope.additionalChargeList1[i].r40D != ""){

                        if(r40==""){
                            r40 = parseInt($scope.additionalChargeList1[i].r40D);
                        }else{
                            r40 += parseInt($scope.additionalChargeList1[i].r40D);
                        }
                    }

                    
                }
                if(r40>discharge){
                    $scope.additionalChargeList1[index].r40D = null;
                    logger.logError("Qty should not increase than FLS.");
                    
                }
            }else{
                $scope.additionalChargeList1[index].r40D = null;
                logger.logError("Qty should not increase than FLS."); 
            }
              
         }
        
        
        $scope.checkoog20D = function(index,value){
            var value = parseInt(value);
            if($scope.dischargeList.length>0){
                /*if(value<=$scope.dischargeList[0].oog20){
                    
                }else{
                    $scope.additionalChargeList1[index].oog20D = null;
                    logger.logError("Qty should not increase than FLS.");    
                }*/
                var discharge = $scope.dischargeList[0].oog20;
                var oog20 = ""; 
                for(i=0;i<$scope.additionalChargeList1.length;i++){
                    if($scope.additionalChargeList1[i].oog20D != null && $scope.additionalChargeList1[i].oog20D != ""){

                        if(oog20==""){
                            oog20 = parseInt($scope.additionalChargeList1[i].oog20D);
                        }else{
                            oog20 += parseInt($scope.additionalChargeList1[i].oog20D);
                        }
                    }

                }
                if(oog20>discharge){
                    $scope.additionalChargeList1[index].oog20D = null;
                    logger.logError("Qty should not increase than FLS.");
                    
                }
            }else{
                $scope.additionalChargeList1[index].oog20D = null;
                logger.logError("Qty should not increase than FLS.");   
            }
              
         }
        
        
        $scope.checkoog40D = function(index,value){
            var value = parseInt(value);
            if($scope.dischargeList.length>0){
                /*if(value<=$scope.dischargeList[0].oog40){
                    
                }else{
                    $scope.additionalChargeList1[index].oog40D = null;
                    logger.logError("Qty should not increase than FLS.");    
                } */ 
                var discharge = $scope.dischargeList[0].oog40;
                var oog40 = ""; 
                for(i=0;i<$scope.additionalChargeList1.length;i++){
                    if($scope.additionalChargeList1[i].oog40D != null && $scope.additionalChargeList1[i].oog40D != ""){

                        if(oog40==""){
                            oog40 = parseInt($scope.additionalChargeList1[i].oog40D);
                        }else{
                            oog40 += parseInt($scope.additionalChargeList1[i].oog40D);
                        }
                    }

                    
                }
                if(oog40>discharge){
                    $scope.additionalChargeList1[index].oog40D = null;
                    logger.logError("Qty should not increase than FLS.");
                    
                }
            }else{
                $scope.additionalChargeList1[index].oog40D = null;
                logger.logError("Qty should not increase than FLS.");  
            }
              
         }
        
        
        $scope.checkimco20D = function(index,value){
            var value = parseInt(value);
            if($scope.dischargeList.length>0){
                /*if(value<=$scope.dischargeList[0].imco20){
                    
                }else{
                    $scope.additionalChargeList1[index].imco20D = null;
                    logger.logError("Qty should not increase than FLS.");    
                }*/ 
                var discharge = $scope.dischargeList[0].imco20;
                var imco20 = ""; 
                for(i=0;i<$scope.additionalChargeList1.length;i++){
                    if($scope.additionalChargeList1[i].imco20D != null && $scope.additionalChargeList1[i].imco20D != ""){
                        if(imco20==""){
                            imco20 = parseInt($scope.additionalChargeList1[i].imco20D);
                        }else{
                            imco20 += parseInt($scope.additionalChargeList1[i].imco20D);
                        } 
                    }

                    
                    
                }
                if(imco20>discharge){
                    $scope.additionalChargeList1[index].imco20D = null;
                    logger.logError("Qty should not increase than FLS.");
                    
                }
            }else{
                $scope.additionalChargeList1[index].imco20D = null;
                logger.logError("Qty should not increase than FLS.");  
            }
              
         }
        
        
        $scope.checkimco40D = function(index,value){
            var value = parseInt(value);
            if($scope.dischargeList.length>0){
                /*if(value<=$scope.dischargeList[0].imco40){
                    
                }else{
                    $scope.additionalChargeList1[index].imco40D = null;
                    logger.logError("Qty should not increase than FLS.");    
                } */ 
                var discharge = $scope.dischargeList[0].imco40;
                var imco40 = ""; 
                for(i=0;i<$scope.additionalChargeList1.length;i++){
                    if($scope.additionalChargeList1[i].imco40D != null && $scope.additionalChargeList1[i].imco40D != ""){
                        if(imco40==""){
                            imco40 = parseInt($scope.additionalChargeList1[i].imco40D);
                        }else{
                            imco40 += parseInt($scope.additionalChargeList1[i].imco40D);
                        } 
                    }
                    
                }
                if(imco40>discharge){
                    $scope.additionalChargeList1[index].imco40D = null;
                    logger.logError("Qty should not increase than FLS.");
                    
                }
            }else{
                $scope.additionalChargeList1[index].imco40D = null;
                logger.logError("Qty should not increase than FLS."); 
            }
              
         }
        
        
        $scope.checkflexi20D = function(index,value){
            var value = parseInt(value);
            if($scope.dischargeList.length>0){
                /*if(value<=$scope.dischargeList[0].flexi20){
                    
                }else{
                    $scope.additionalChargeList1[index].flexi20D = null;
                    logger.logError("Qty should not increase than FLS.");    
                }*/
                var discharge = $scope.dischargeList[0].flexi20;
                var flexi20 = ""; 
                for(i=0;i<$scope.additionalChargeList1.length;i++){
                    if($scope.additionalChargeList1[i].flexi20D != null && $scope.additionalChargeList1[i].flexi20D != ""){
                        if(flexi20==""){
                            flexi20 = parseInt($scope.additionalChargeList1[i].flexi20D);
                        }else{
                            flexi20 += parseInt($scope.additionalChargeList1[i].flexi20D);
                        } 
                    }
                   
                }
                if(flexi20>discharge){
                    $scope.additionalChargeList1[index].flexi20D = null;
                    logger.logError("Qty should not increase than FLS.");
                    
                }
            }else{
                $scope.additionalChargeList1[index].flexi20D = null;
                logger.logError("Qty should not increase than FLS.");
            }
              
         }
        
        
        $scope.checkflexi40D = function(index,value){
            var value = parseInt(value);
            if($scope.dischargeList.length>0){
                /*if(value<=$scope.dischargeList[0].flexi40){
                    
                }else{
                    $scope.additionalChargeList1[index].flexi40D = null;
                    logger.logError("Qty should not increase than FLS.");    
                }*/
                var discharge = $scope.dischargeList[0].flexi40;
                var flexi40 = ""; 
                for(i=0;i<$scope.additionalChargeList1.length;i++){
                    if($scope.additionalChargeList1[i].flexi40D != null && $scope.additionalChargeList1[i].flexi40D != ""){
                        if(flexi40==""){
                            flexi40 = parseInt($scope.additionalChargeList1[i].flexi40D);
                        }else{
                            flexi40 += parseInt($scope.additionalChargeList1[i].flexi40D);
                        }
                    }
                    
                }
                if(flexi40>discharge){
                    $scope.additionalChargeList1[index].flexi40D = null;
                    logger.logError("Qty should not increase than FLS.");
                    
                }
            }else{
                $scope.additionalChargeList1[index].flexi40D = null;
                logger.logError("Qty should not increase than FLS."); 
            }
              
         }
        
        
        $scope.checkdi20D = function(index,value){
            var value = parseInt(value);
            if($scope.dischargeList.length>0){
                /*if(value<=$scope.dischargeList[0].di20){
                    
                }else{
                    $scope.additionalChargeList1[index].di20D = null;
                    logger.logError("Qty should not increase than FLS.");    
                }*/
                var discharge = $scope.dischargeList[0].di20;
                var di20 = ""; 
                for(i=0;i<$scope.additionalChargeList1.length;i++){
                    if($scope.additionalChargeList1[i].di20D != null && $scope.additionalChargeList1[i].di20D != ""){

                        if(di20==""){
                            di20 = parseInt($scope.additionalChargeList1[i].di20D);
                        }else{
                            di20 += parseInt($scope.additionalChargeList1[i].di20D);
                        }
                        
                    }

                }
                if(di20>discharge){
                    $scope.additionalChargeList1[index].di20D = null;
                    logger.logError("Qty should not increase than FLS.");
                    
                }
            }else{
                $scope.additionalChargeList1[index].di20D = null;
                logger.logError("Qty should not increase than FLS.");  
            }
              
         }
        
        
        $scope.checkdi40D = function(index,value){
            var value = parseInt(value);
            if($scope.dischargeList.length>0){
                /*if(value<=$scope.dischargeList[0].di40){
                    
                }else{
                    $scope.additionalChargeList1[index].di40D = null;
                    logger.logError("Qty should not increase than FLS.");    
                }*/ 
                var discharge = $scope.dischargeList[0].di40;
                var di40 = ""; 
                for(i=0;i<$scope.additionalChargeList1.length;i++){
                    if($scope.additionalChargeList1[i].di40D != null && $scope.additionalChargeList1[i].di40D != ""){

                        if(di40==""){
                            di40 = parseInt($scope.additionalChargeList1[i].di40D);
                        }else{
                            di40 += parseInt($scope.additionalChargeList1[i].di40D);
                        } 
                    }

                }
                if(di40>discharge){
                    $scope.additionalChargeList1[index].di40D = null;
                    logger.logError("Qty should not increase than FLS.");
                    
                }
            }else{
                $scope.additionalChargeList1[index].di40D = null;
                logger.logError("Qty should not increase than FLS.");
            }
              
         }
        
        $scope.$watchCollection('[additionalCharge.voyageNo, additionalCharge.portCode]', function(newVal,oldVal) {

            
            if (newVal != '' && newVal != undefined ){
               
                
                $http.post('app/additionalChargeDA/loadList', $scope.additionalCharge).success(function(datas) {
                    console.log(datas);
                        $scope.loadList = datas;
                    
                }).error(function(data) {

                });
                
               
            }
          
        });
        
        
        
        
        $scope.$watchCollection('[additionalCharge.voyageNo, additionalCharge.portCode]', function(newVal,oldVal) {
            
            if ((newVal[0] != '' && newVal[0] != undefined ) && (newVal[1] != '' && newVal[1] != undefined )){
               
                $http.post('app/additionalChargeDA/dischargeList', $scope.additionalCharge).success(function(datas) {
                    console.log(datas);
                        $scope.dischargeList = datas;
                    
                }).error(function(data) {

                });
                
               
            }
          
        });
        
        

  
    
    $scope.reset = function() {

                $scope.additionalCharge.costType = '';
                $scope.additionalCharge.disbursemnetCode = '';
                $scope.additionalCharge.disdisbursemnetDate = '';
                $scope.additionalCharge.companyCode = '';
                $scope.additionalCharge.companyName = '';
                $scope.additionalCharge.supplierName = '';
                $scope.additionalCharge.supplierCode = '';
                $scope.additionalCharge.vesselName = '';
                $scope.additionalCharge.vesselCode = '';
                $scope.additionalCharge.month = 0;
                $scope.additionalCharge.year = 0;
                $scope.additionalCharge.voyageNo = '';
                $scope.additionalCharge.disbursementMode = 'F';
                $scope.additionalCharge.portName = '';
                $scope.additionalCharge.portCode = '';
                $scope.additionalCharge.portSequence = 0;
                $scope.additionalCharge.agentName = '';
                $scope.additionalCharge.slotAccName = '';
                $scope.additionalCharge.slotAccCode = 'BA1000';
                $scope.additionalCharge.partyInvoiceNo = '';
                $scope.additionalCharge.partyInvoiceDate = '';
                $scope.additionalCharge.purchaseNo = '';
                $scope.additionalCharge.dueDate = '';
                $scope.additionalCharge.currencyCode = '';
                $scope.additionalCharge.currencyName = '';
                $scope.additionalCharge.exchangeRate = 0.0;
                $scope.additionalCharge.amountLocal = 0.0;
                $scope.additionalCharge.amountUsd = 0.0;
                $scope.additionalCharge.description = '';
                $scope.additionalCharge.arrivalDate = '';
                $scope.additionalCharge.sailedDate = '';
                $scope.additionalCharge.grt =0;
                $scope.additionalCharge.nrt = 0;
                $scope.additionalCharge.status = '';
                $scope.additionalCharge.submit='';
                $scope.additionalCharge.createdBy = '';
                $scope.additionalCharge.submittedBy = '';
                $scope.additionalCharge.containerList = [];
                $scope.additionalCharge.credittables = [];
                $scope.additionalCharge.operationtables = [];

                $scope.additionalCharge.delDtlIds= [];
                $scope.additionalCharge.totalLocalAmount = 0.0;
                $scope.additionalCharge.totalUsdAmount = 0.0;
                $scope.additionalCharge.grandTotalLocalAmount= 0.0;
                $scope.additionalCharge.grandTotalUsdAmount = 0.0;
                $scope.additionalCharge.outBoundLaden = 0;
                $scope.additionalCharge.outBoundEmpty = 0;
                $scope.additionalCharge.inBoundLaden = 0;
                $scope.additionalCharge.inBoundEmpty = 0;
                $scope.additionalCharge.outBoundLaden40 = 0;
                $scope.additionalCharge.outBoundEmpty40 = 0;
                $scope.additionalCharge.inBoundLaden40 = 0;
                $scope.additionalCharge.inBoundEmpty40 = 0;
                $scope.additionalCharge.indiaPort = false;
                $scope.additionalCharge.status ='';
                $scope.files = [];
                $scope.additionalCharge.message = '';

    }

    
  
  
    $http.get('app/agencyTariffDetails/vessel').success(function(datas) {
        $scope.vesselList = datas.lAgencyTariffDetailBean;
      //  $scope.defaultvesselList = datas.lPortTariffBean;
        $scope.tab = 0;
    }).error(function(data) {

    });
    
    $scope.voyageList=[]
    $scope.$watch('additionalCharge.vesselCode', function(newValue, oldValue) {
        var tempvoyagelist = [];
        if (newValue != '' && newValue != undefined) {
            $http.get('app/commonUtility/voyageList?vesselCode='+newValue).success(function(datas) {
                console.log(datas);
                $scope.voyageList = datas;
            }).error(function(data) {

            });
        }

    });
    $scope.$watch('additionalCharge.voyageNo', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $scope.portList1 = [];
            $http.post('app/agencyTariffDetails/port', newValue).success(function(datas) {
                datas.lAgencyTariffDetailBean;
                for(i=0;i<datas.lAgencyTariffDetailBean.length;i++){
                    if(datas.lAgencyTariffDetailBean[i].portCode=='KRPUS' || datas.lAgencyTariffDetailBean[i].portCode=='KRKAN'){
                        $scope.portList1.push(datas.lAgencyTariffDetailBean[i]); 
                        $scope.portList = $scope.portList1
                    }  
                  }
            }).error(function(data) {

            });
            $scope.vessel = newValue.vessel;
            $scope.additionalCharge.port = '';

        } 
    });
    
    
    
    $scope.save = function(list) {
        console.log("save");
        $scope.checkNull();
        var obj={
                bean:$scope.additionalCharge,
                credittables: $scope.additionalChargeList
        }; 
        
        $http.post('app/additionalChargeDA/save', obj).success(function(data) {
        console.log(data);
         if(data.success==true){
             logger.logSuccess("Saved Succesfully!");
             $state.go('app.operations.additionalCharge')
             
         }else{
             logger.logError("Not Saved !");  
         }          
        
    });
 
    };
    
    $scope.checkNull = function(){
        for(var i=0;i < $scope.additionalChargeList.length;i++){
           if( $scope.additionalChargeList[i].m20 == "" || $scope.additionalChargeList[i].m20 == null ){
               $scope.additionalChargeList[i].m20 = 0;
           }
           if( $scope.additionalChargeList[i].m40 == "" || $scope.additionalChargeList[i].m40 == null ){
               $scope.additionalChargeList[i].m40 = 0;
           }
           if( $scope.additionalChargeList[i].m45 == "" || $scope.additionalChargeList[i].m45 == null ){
               $scope.additionalChargeList[i].m45 = 0;
           }
           if( $scope.additionalChargeList[i].d20 == "" || $scope.additionalChargeList[i].d20 == null ){
               $scope.additionalChargeList[i].d20 = 0;
           }
           if( $scope.additionalChargeList[i].d40 == "" || $scope.additionalChargeList[i].d40 == null ){
               $scope.additionalChargeList[i].d40 = 0;
           }
           if( $scope.additionalChargeList[i].d45 == "" || $scope.additionalChargeList[i].d45 == null ){
               $scope.additionalChargeList[i].d45 = 0;
           }
           if( $scope.additionalChargeList[i].r20 == "" || $scope.additionalChargeList[i].r20 == null ){
               $scope.additionalChargeList[i].r20 = 0;
           }
           if( $scope.additionalChargeList[i].r40 == "" || $scope.additionalChargeList[i].r40 == null ){
               $scope.additionalChargeList[i].r40 = 0;
           }
           if( $scope.additionalChargeList[i].oog20 == "" || $scope.additionalChargeList[i].oog20 == null ){
               $scope.additionalChargeList[i].oog20 = 0;
           }
           if( $scope.additionalChargeList[i].oog40 == "" || $scope.additionalChargeList[i].oog40 == null ){
               $scope.additionalChargeList[i].oog40 = 0;
           }
           if( $scope.additionalChargeList[i].imco20 == "" || $scope.additionalChargeList[i].imco20 == null ){
               $scope.additionalChargeList[i].imco20 = 0;
           }
           if( $scope.additionalChargeList[i].imco40 == "" || $scope.additionalChargeList[i].imco40 == null ){
               $scope.additionalChargeList[i].imco40 = 0;
           }
           if( $scope.additionalChargeList[i].flexi20 == "" || $scope.additionalChargeList[i].flexi20 == null ){
               $scope.additionalChargeList[i].flexi20 = 0;
           }
           if( $scope.additionalChargeList[i].flexi40 == "" || $scope.additionalChargeList[i].flexi40 == null ){
               $scope.additionalChargeList[i].flexi40 = 0;
           }
           if( $scope.additionalChargeList[i].di20 == "" || $scope.additionalChargeList[i].di20 == null ){
               $scope.additionalChargeList[i].di20 = 0;
           }
           if( $scope.additionalChargeList[i].di40 == "" || $scope.additionalChargeList[i].di40 == null ){
               $scope.additionalChargeList[i].di40 = 0;
           }
          
            
        }
    }
    
    
    
    
    $scope.checkNull1 = function(){
        for(var i=0;i < $scope.additionalChargeList1.length;i++){
           if( $scope.additionalChargeList1[i].m20D == "" || $scope.additionalChargeList1[i].m20D == null ){
               $scope.additionalChargeList1[i].m20D = 0;
           }
           if( $scope.additionalChargeList1[i].m40D == "" || $scope.additionalChargeList1[i].m40D == null ){
               $scope.additionalChargeList1[i].m40D = 0;
           }
           if( $scope.additionalChargeList1[i].m45D == "" || $scope.additionalChargeList1[i].m45D == null ){
               $scope.additionalChargeList1[i].m45D = 0;
           }
           if( $scope.additionalChargeList1[i].d20D == "" || $scope.additionalChargeList1[i].d20D == null ){
               $scope.additionalChargeList1[i].d20D = 0;
           }
           if( $scope.additionalChargeList1[i].d40D == "" || $scope.additionalChargeList1[i].d40D == null ){
               $scope.additionalChargeList1[i].d40D = 0;
           }
           if( $scope.additionalChargeList1[i].d45D == "" || $scope.additionalChargeList1[i].d45D == null ){
               $scope.additionalChargeList1[i].d45D = 0;
           }
           if( $scope.additionalChargeList1[i].r20D == "" || $scope.additionalChargeList1[i].r20D == null ){
               $scope.additionalChargeList1[i].r20D = 0;
           }
           if( $scope.additionalChargeList1[i].r40D == "" || $scope.additionalChargeList1[i].r40D == null ){
               $scope.additionalChargeList1[i].r40D = 0;
           }
           if( $scope.additionalChargeList1[i].oog20D == "" || $scope.additionalChargeList1[i].oog20D == null ){
               $scope.additionalChargeList1[i].oog20D = 0;
           }
           if( $scope.additionalChargeList1[i].oog40D == "" || $scope.additionalChargeList1[i].oog40D == null ){
               $scope.additionalChargeList1[i].oog40D = 0;
           }
           if( $scope.additionalChargeList1[i].imco20D == "" || $scope.additionalChargeList1[i].imco20D == null ){
               $scope.additionalChargeList1[i].imco20D = 0;
           }
           if( $scope.additionalChargeList1[i].imco40D == "" || $scope.additionalChargeList1[i].imco40D == null ){
               $scope.additionalChargeList1[i].imco40D = 0;
           }
           if( $scope.additionalChargeList1[i].flexi20D == "" || $scope.additionalChargeList1[i].flexi20D == null ){
               $scope.additionalChargeList1[i].flexi20D = 0;
           }
           if( $scope.additionalChargeList1[i].flexi40D == "" || $scope.additionalChargeList1[i].flexi40D == null ){
               $scope.additionalChargeList1[i].flexi40D = 0;
           }
           if( $scope.additionalChargeList1[i].di20D == "" || $scope.additionalChargeList1[i].di20D == null ){
               $scope.additionalChargeList1[i].di20D = 0;
           }
           if( $scope.additionalChargeList1[i].di40D == "" || $scope.additionalChargeList1[i].di40D == null ){
               $scope.additionalChargeList1[i].di40D = 0;
           }
          
            
        }
    }
    
        

        if ($stateParams.acId == undefined || $stateParams.acId == null || $stateParams.acId == "") {

            $stateParams.acId = $location.search().disbursementAcctCode
        }

        if ($stateParams.isedit == undefined || $stateParams.isedit == null || $stateParams.isedit == "") {

            $stateParams.isedit = $location.search().isedit
        }
        if ($stateParams.isview == undefined || $stateParams.isview == null || $stateParams.isview == "") {

            $stateParams.isview = $location.search().isview
        }
       
        if ($stateParams.isedit == 'true') {

            $http.post('app/additionalChargeDA/edit', $stateParams.acId).success(function(data) {
                console.log("edit********************************8");
                console.log(data);
                
                $scope.additionalCharge = data;
                
                $scope.additionalChargeList = data.credittables;
                
                $scope.additionalChargeList1 = data.operationtables;
                
                
            }).error(function(data) {
            });

        }
    
        if ($stateParams.isview == 'true') {

            $http.post('app/additionalChargeDA/edit', $stateParams.acId).success(function(data) {
                console.log("edit********************************8");
                console.log(data);
                
                $scope.additionalCharge = data;
                
                $scope.additionalChargeList = data.credittables;
                
                $scope.additionalChargeList1 = data.operationtables;
                
            }).error(function(data) {
            });

        }
        
        $scope.submit = function() {
            
            $scope.additionalCharge.acId = $stateParams.acId;
            
            $('#savebt,#updatebt').attr('disabled', true);

            console.log("update");
            $scope.checkNull();
            $scope.checkNull1();
            var obj={
                    bean: $scope.additionalCharge,
                    credittables: $scope.additionalChargeList,           
                    operationtables: $scope.additionalChargeList1
            };
            $http.post('app/additionalChargeDA/update', obj).success(function(data) {
            console.log(data);
             if(data.success==true){
                 logger.logSuccess("Updated Succesfully!");
                 $state.go('app.operations.additionalCharge')
                 
             }else{
                 logger.logError("Not Updated...!");  
             }          
            
        });
     
        
            
            

        };
    


 
});
