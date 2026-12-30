app.controller('supplierFeedbackEditCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, $window, $state, sharedProperties) {

    $scope.viewDisable=true;
    $scope.physicalSupplierList=[];
    $scope.portList=[];
    $scope.purchaseOrder={
            purchaseOrderNo : '',
            vessel : '',
            vesselId : '',
            voyage : '',
            supplierDate : '',
            supplierName : '',
            totalBunkerQty : '',
            totalBunkerValue : '',
            remarks : '',
            contactPerson : '',
            port : '',
            address : '',
            telephoneNo : '',
            faxNo : '',
            supplierCode : '',
            requestNo : '',
            supplyDate : '',
            bunkerConf : '',
            physicalSupplier:'',
            nominationDate :'',
            marketRate :'',
            bndNo :'',
            creditNo :'',
            portSubField : '',
            purchaseTable : []
    }

   $scope.getDropdownvalue1 = function() {       
         $http.get('bunkerRequest/getport').success(function(datas) {           
             $scope.portList = datas.portofSupplyList;
            }).error(function(datas) {
         });
     }
     $scope.getDropdownvalue1();
    
    $scope.cancel=function(){
        $state.go('app.commercial.purchaseOrder.list');
    }
    
    $('.datetimepick').datetimepicker({
        format : 'DD/MM/YYYY',
    });
    
    $('.nominateddatetimepick').datetimepicker({
        format : 'DD/MM/YYYY',
    });
    
     $scope.sDays = [  {"id" : "0","text" : "0"},{"id" : "1","text" : "1"},{"id" : "2","text" : "2"},{"id" : "3","text" : "3"},{"id" : "4","text" : "4"},
                           {"id" : "5","text" : "5"},{"id" : "6","text" : "6"},{"id" : "7","text" : "7"},{"id" : "8","text" : "8"},
                           {"id" : "9","text" : "9"},{"id" : "10","text" : "10"},{"id" : "11","text" : "11"},{"id" : "12","text" : "12"},
                           {"id" : "13","text" : "13"},{"id" : "14","text" : "14"},{"id" : "15","text" : "15"},{"id" : "16","text" : "16"},
                           {"id" : "17","text" : "17"},{"id" : "18","text" : "18"},{"id" : "19","text" : "19"},{"id" : "20","text" : "20"},
                           {"id" : "21","text" : "21"},{"id" : "22","text" : "22"},{"id" : "23","text" : "23"},{"id" : "24","text" : "24"},
                           {"id" : "25","text" : "25"},{"id" : "26","text" : "26"},{"id" : "27","text" : "27"},{"id" : "28","text" : "28"},
                           {"id" : "29","text" : "29"},{"id" : "30","text" : "30"},{"id" : "31","text" : "31"},{"id" : "32","text" : "32"},
                           {"id" : "33","text" : "33"},{"id" : "34","text" : "34"},{"id" : "35","text" : "35"},{"id" : "36","text" : "36"},
                           {"id" : "37","text" : "37"},{"id" : "38","text" : "38"},{"id" : "39","text" : "39"},{"id" : "40","text" : "40"},
                           {"id" : "41","text" : "41"},{"id" : "42","text" : "42"},{"id" : "43","text" : "43"},{"id" : "44","text" : "44"},
                           {"id" : "45","text" : "45"},{"id" : "46","text" : "46"},{"id" : "47","text" : "47"},{"id" : "48","text" : "48"},
                           {"id" : "49","text" : "49"},{"id" : "50","text" : "50"},{"id" : "51","text" : "51"},{"id" : "52","text" : "52"},
                           {"id" : "53","text" : "53"},{"id" : "54","text" : "54"},{"id" : "55","text" : "55"},{"id" : "56","text" : "56"},
                           {"id" : "56","text" : "56"},{"id" : "57","text" : "57"},{"id" : "58","text" : "58"},{"id" : "59","text" : "59"},
                           {"id" : "60","text" : "60"}]; 
    
    var purchaseId = $location.search().purchaseId;
    $http.post('purchaseOrder/edit',purchaseId).success(function(result) {
        console.log(result);
        if(result.success == true){
            $scope.purchaseOrder=result.purchaseOrderBean;
//            $scope.voyage($scope.purchaseOrder.vesselId);
            $scope.calculateQty();
        }else{
            logger.logError("Error in edit");
        }
    });
    
    $scope.getvoyage=function(){
        $http.get('purchaseOrder/voyageList').success(function(response) {
            if(response.success == true){
                $scope.voyageList=response.voyageList;
            }else{
                logger.logError("Error in Voyage List");
            }
        })
        
         
       
    }
    $scope.getvoyage();
    $scope.getPhysicalSupplierValues=function(){
        $http.get('purchaseOrder/getPhysicalSupplierList').success(function(response) {
            if(response.success == true){
                $scope.physicalSupplierList=response.physicalSupplierList;
                console.log("$scope.physicalSupplierList:::::::::::::::");
                console.log($scope.physicalSupplierList);              
            }else{
                logger.logError("Error in Physical Supplier List");
            }
        })
    }
    $scope.getPhysicalSupplierValues();
    /**
     * auto suggest text box for 'physicalSupplier' field
     */
    $scope.fetchSelectedPhysicalSupplier = function($model,purchaseOrder){
        if($scope.physicalSupplierList.length>0){
            angular.forEach($scope.physicalSupplierList, function(key,index){
                if ($model === key.id){
                    purchaseOrder.physicalSupplier = key.id;    
                }else{
                    purchaseOrder.physicalSupplier=$model;
                }  
            })
              
            
        }else{
            purchaseOrder.physicalSupplier=$model;
        }
        return purchaseOrder.physicalSupplier;
      }
    
    $scope.addPhysicalSupplier = function(newPhysicalSupplierValue){
        if(newPhysicalSupplierValue!="" && newPhysicalSupplierValue!=undefined && newPhysicalSupplierValue!=null){
            $http.post('purchaseOrder/addPhysicalSupplier?newPhysicalSupplier='+newPhysicalSupplierValue).success(function(response) {
                if(response.success == true){
                    logger.logSuccess("Physical Supplier Updated Successfully");
                    $scope.getPhysicalSupplierValues();
                    $scope.purchaseOrder.physicalSupplier=newPhysicalSupplierValue;
                }else{
                    logger.logError("Physical Supplier Already Exists");
                }
            })
        }else{
            logger.logError("Please Enter Physical Supplier..!");
        }
       
    }
    
    $scope.calculateQty=function(qtySupplied,$index,row){
        var totalBunkerQty = 0;
        var totalBunkerValue = 0;
        var table= $scope.purchaseOrder.purchaseTable;
        for(var i=0;i<table.length;i++){
        if($scope.purchaseOrder.purchaseTable[i].bunkerId == "BT005" || $scope.purchaseOrder.purchaseTable[i].bunkerId == "BT006"|| $scope.purchaseOrder.purchaseTable[i].bunkerId == "BT004" || $scope.purchaseOrder.purchaseTable[i].bunkerId == "BT015"){
        if($scope.purchaseOrder.purchaseTable[i].amountUnit!=0 && $scope.purchaseOrder.purchaseTable[i].amountUnit!=""){
            $scope.purchaseOrder.purchaseTable[i].amount = parseFloat($scope.purchaseOrder.purchaseTable[i].amountUnit) * 1;
            totalBunkerValue=parseFloat(totalBunkerValue) + parseFloat($scope.purchaseOrder.purchaseTable[i].amount);
        }
    } else if($scope.purchaseOrder.purchaseTable[i].bunkerId == "BT013"){
        if($scope.purchaseOrder.purchaseTable[i].amountUnit!=0 && $scope.purchaseOrder.purchaseTable[i].amountUnit!=""){
            $scope.purchaseOrder.purchaseTable[i].amount = parseFloat($scope.purchaseOrder.purchaseTable[i].amountUnit) * 1;
            totalBunkerValue=parseFloat(totalBunkerValue) - parseFloat(Math.abs($scope.purchaseOrder.purchaseTable[i].amount));
        }
    } else{
        if($scope.purchaseOrder.purchaseTable[i].qtySupplied!=0 && $scope.purchaseOrder.purchaseTable[i].qtySupplied!=""){
            totalBunkerQty = parseFloat(totalBunkerQty) + parseFloat($scope.purchaseOrder.purchaseTable[i].qtySupplied);
            
               $scope.purchaseOrder.purchaseTable[i].amount = (parseFloat($scope.purchaseOrder.purchaseTable[i].qtySupplied) * parseFloat($scope.purchaseOrder.purchaseTable[i].amountUnit)).toFixed(3);
            totalBunkerValue=parseFloat(totalBunkerValue) + parseFloat($scope.purchaseOrder.purchaseTable[i].amount);
        }else{
            $scope.purchaseOrder.purchaseTable[i].amount=0;
        }  
    }
       
    $scope.purchaseOrder.totalBunkerQty=parseFloat(totalBunkerQty);
    $scope.purchaseOrder.totalBunkerValue=parseFloat(totalBunkerValue).toFixed(3);
        }
         
    }
    
    $scope.update=function(purchaseOrderForm,purchaseOrder){
        debugger;
        $scope.purchaseOrder.nominationDate = $('#nominationDate').val();
        $scope.purchaseOrder.supplierDate = $('#supplierDate').val();
        angular.forEach($scope.purchaseOrder.purchaseTable, function(row, index) {
            if (row.typeOfFuel == 'FO BARGING FEE' && (row.bunkerId == '' ||row.bunkerId == null)) {
                row.bunkerId = "BT005";
            }else if(row.typeOfFuel == 'GO BARGING FEE' && (row.bunkerId == '' ||row.bunkerId == null)){
                row.bunkerId = 'BT006';
            }else if(row.typeOfFuel == 'Barging Fee' && (row.bunkerId == '' ||row.bunkerId == null)){
                row.bunkerId = 'BT015';
            }else if(row.typeOfFuel == 'Credit Note' && (row.bunkerId == '' ||row.bunkerId == null)){
                row.bunkerId = 'BT013';
            }else if(row.typeOfFuel == 'Miscellaneous' && (row.bunkerId == '' ||row.bunkerId == null)){
                row.bunkerId = 'BT004';
            }        
        });
        console.log($scope.purchaseOrder);
        $http.post('purchaseOrder/update',$scope.purchaseOrder).success(function(response) {
            if(response.success == true){
                logger.logSuccess("Purchase Order Updated Successfully");
                $scope.cancel();
            }else{
                logger.logError("Error in Voyage List");
            }
        })
    }
    
    $scope.reset=function(){
        $http.post('purchaseOrder/edit',purchaseId).success(function(result) {
            console.log(result);
            if(result.success == true){
                $scope.purchaseOrder=result.purchaseOrderBean;
            }else{
                logger.logError("Error in edit");
            }
        });
    }
    
    $scope.printPurchaseOrder = function(purchaseOrderNo){
        var url = 'purchaseOrder/print?purchaseOrderNo=' + purchaseOrderNo;
        var wnd = $window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
        wnd.print();   
     }
    
    //$scope.fuelType = ['FO BARGING FEE','GO BARGING FEE','Credit Note'];
    $scope.fuelType = ['Barging Fee','Credit Note','Miscellaneous'];
    $scope.addRowCnt = 0;
    $scope.Fo = 'N';$scope.Bo = 'N';$scope.cN = 'N';$scope.misC = 'N';
    
    $scope.addRow = function(credittables) {
        var len = credittables.length;        
        angular.forEach( credittables, function( row, index ) {
            if ( row.typeOfFuel == 'FO BARGING FEE' ) {
                $scope.Fo = 'Y';
            } else if ( row.typeOfFuel == 'GO BARGING FEE' ) {
                $scope.Bo = 'Y';
            } else if ( row.typeOfFuel == 'Barging Fee' ) {
                $scope.Bo = 'Y';
            } else if ( row.typeOfFuel == 'Credit Note' ) {
                $scope.cN = 'Y';
            } else if ( row.typeOfFuel == 'Miscellaneous' ) {
                $scope.misC = 'Y';
            }
        });
        if($scope.addRowCnt < 2 && ($scope.Fo == 'N' || $scope.Bo == 'N' || $scope.cN == 'N' || $scope.misC == 'N')){
           
/*            if ($scope.Fo == 'N' && !( 'FO BARGING FEE' in $scope.fuelType )) {
                $scope.fuelType.push('FO BARGING FEE');
            }if($scope.Bo == 'N' && !( 'GO BARGING FEE' in $scope.fuelType )){
                $scope.fuelType.push('GO BARGING FEE');
            }*/
            
            var table = {
                    section:'',
                    typeOfFuel:'',
                    qtyReq:0,
                    grade:'-',
                    amountUnit:'',
                    bunkerId:'',
                    qtySupplied:0,
                    marketRateDtl:0,
					bwPlattsPort : '',
                    amount:'',
                    tableAdd:'Y'
                 };
            table.siNo = len+1;
            credittables.push(table);
            $scope.addRowCnt = $scope.addRowCnt + 1;
        }
    };
    var list = [];
    $scope.removeRow = function(credittables) {
        debugger;        
        $scope.tablerow = [];
        $scope.fulerow = [];
        angular.forEach(credittables, function(row, index) {
            var check = row.section;
            console.log(index);
            if (check == undefined || check == "" || row.typeOfFuel == 'Fuel Oil' || row.typeOfFuel == 'Gas Oil') {
                $scope.tablerow.push(row);
            } else {
                    list.push(index);
/*                    if (row.typeOfFuel == 'FO BARGING FEE') {
                        $scope.Fo = 'N'; $scope.fulerow = ['GO BARGING FEE'];
                    }else if(row.typeOfFuel == 'GO BARGING FEE'){
                        $scope.Bo = 'N'; $scope.fulerow = ['FO BARGING FEE'];
                    } */
                    if($scope.addRowCnt > 0)
                         $scope.addRowCnt = $scope.addRowCnt - 1;
            }
        });
        $scope.purchaseOrder.purchaseTable = $scope.tablerow;
        //$scope.fuelType = $scope.fulerow;
    };
    
    $scope.calculateTotalAmt = function(rowObj,qtySupplied,$index,row){
        rowObj.amount = rowObj.amountUnit;
        
        var totalBunkerQty = 0;
        var totalBunkerValue = 0;
        var table= $scope.purchaseOrder.purchaseTable;
        
        for ( var i = 0; i < table.length; i++ ) {


            if ( $scope.purchaseOrder.purchaseTable[i].bunkerId == "BT005" || $scope.purchaseOrder.purchaseTable[i].bunkerId == "BT006" || $scope.purchaseOrder.purchaseTable[i].bunkerId == "BT004" || $scope.purchaseOrder.purchaseTable[i].bunkerId == "BT015") {
                if ( $scope.purchaseOrder.purchaseTable[i].amountUnit != 0 && $scope.purchaseOrder.purchaseTable[i].amountUnit != "" ) {
                    $scope.purchaseOrder.purchaseTable[i].amount = parseFloat( $scope.purchaseOrder.purchaseTable[i].amountUnit ) * 1;
                    totalBunkerValue = parseFloat( totalBunkerValue ) + parseFloat( $scope.purchaseOrder.purchaseTable[i].amount );
                }
            } else if ( $scope.purchaseOrder.purchaseTable[i].bunkerId == "BT013" ) {
                if ( $scope.purchaseOrder.purchaseTable[i].amountUnit != 0 && $scope.purchaseOrder.purchaseTable[i].amountUnit != "" ) {
                    $scope.purchaseOrder.purchaseTable[i].amount = parseFloat( $scope.purchaseOrder.purchaseTable[i].amountUnit ) * 1;
                    totalBunkerValue = parseFloat( totalBunkerValue ) - parseFloat( Math.abs( $scope.purchaseOrder.purchaseTable[i].amount ) );
                }
            } else {
                if ( $scope.purchaseOrder.purchaseTable[i].qtySupplied != 0 && $scope.purchaseOrder.purchaseTable[i].qtySupplied != "" ) {
                    totalBunkerQty = parseFloat( totalBunkerQty ) + parseFloat( $scope.purchaseOrder.purchaseTable[i].qtySupplied );

                    $scope.purchaseOrder.purchaseTable[i].amount = ( parseFloat( $scope.purchaseOrder.purchaseTable[i].qtySupplied ) * parseFloat( $scope.purchaseOrder.purchaseTable[i].amountUnit ) ).toFixed( 3 );
                    totalBunkerValue = parseFloat( totalBunkerValue ) + parseFloat( $scope.purchaseOrder.purchaseTable[i].amount );
                }
            }

            $scope.purchaseOrder.totalBunkerQty = parseFloat( totalBunkerQty );
            $scope.purchaseOrder.totalBunkerValue = parseFloat( totalBunkerValue ).toFixed( 3 );

        }
    };
    
    
    $scope.setbunkerid = function(rowObj){
        if(rowObj.typeOfFuel == "FO BARGING FEE"){
            rowObj.bunkerId = "BT005";
        }else if (rowObj.typeOfFuel == "GO BARGING FEE") {
            rowObj.bunkerId = "BT006";
        }else if (rowObj.typeOfFuel == "Barging Fee") {
            rowObj.bunkerId = "BT015";
        } else if (rowObj.typeOfFuel == "Credit Note") {
            rowObj.bunkerId = "BT013";
        } else if (rowObj.typeOfFuel == "Miscellaneous") {
            rowObj.bunkerId = "BT004";
        }
    };
    
    $scope.$watch('purchaseOrder.purchaseTable.typeOfFuel',function(newValue, oldValue){
        angular.forEach($scope.purchaseOrder.purchaseTable, function(row, index) {
             if(newValue == row.typeOfFuel){
                 row.typeOfFuel = '';
             }
        });
    });
    
})
app.controller('supplierFeedbackViewCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, $window, $state, sharedProperties) {

    $scope.viewDisable=true;
    $scope.physicalSupplierList=[];
    $scope.purchaseOrder={
            purchaseOrderNo : '',
            vessel : '',
            vesselId : '',
            voyage : '',
            supplierDate : '',
            supplierName : '',
            totalBunkerQty : '',
            totalBunkerValue : '',
            remarks : '',
            contactPerson : '',
            port : '',
            address : '',
            telephoneNo : '',
            faxNo : '',
            supplierCode : '',
            requestNo : '',
            supplyDate : '',
            bunkerConf : '',
            physicalSupplier:'',
            nominationDate :'',
            marketRate :'',
            bndNo :'',
            purchaseTable : []
    }
    
    $scope.cancel=function(){
        $state.go('app.commercial.purchaseOrder.list');
    }
    
    $('.datetimepick').datetimepicker({
        format : 'DD/MM/YYYY',
    });
    
    $('.nominateddatetimepick').datetimepicker({
        format : 'DD/MM/YYYY',
    });
    
     $scope.sDays = [  {"id" : "0","text" : "0"},{"id" : "1","text" : "1"},{"id" : "2","text" : "2"},{"id" : "3","text" : "3"},{"id" : "4","text" : "4"},
                           {"id" : "5","text" : "5"},{"id" : "6","text" : "6"},{"id" : "7","text" : "7"},{"id" : "8","text" : "8"},
                           {"id" : "9","text" : "9"},{"id" : "10","text" : "10"},{"id" : "11","text" : "11"},{"id" : "12","text" : "12"},
                           {"id" : "13","text" : "13"},{"id" : "14","text" : "14"},{"id" : "15","text" : "15"},{"id" : "16","text" : "16"},
                           {"id" : "17","text" : "17"},{"id" : "18","text" : "18"},{"id" : "19","text" : "19"},{"id" : "20","text" : "20"},
                           {"id" : "21","text" : "21"},{"id" : "22","text" : "22"},{"id" : "23","text" : "23"},{"id" : "24","text" : "24"},
                           {"id" : "25","text" : "25"},{"id" : "26","text" : "26"},{"id" : "27","text" : "27"},{"id" : "28","text" : "28"},
                           {"id" : "29","text" : "29"},{"id" : "30","text" : "30"},{"id" : "31","text" : "31"},{"id" : "32","text" : "32"},
                           {"id" : "33","text" : "33"},{"id" : "34","text" : "34"},{"id" : "35","text" : "35"},{"id" : "36","text" : "36"},
                           {"id" : "37","text" : "37"},{"id" : "38","text" : "38"},{"id" : "39","text" : "39"},{"id" : "40","text" : "40"},
                           {"id" : "41","text" : "41"},{"id" : "42","text" : "42"},{"id" : "43","text" : "43"},{"id" : "44","text" : "44"},
                           {"id" : "45","text" : "45"},{"id" : "46","text" : "46"},{"id" : "47","text" : "47"},{"id" : "48","text" : "48"},
                           {"id" : "49","text" : "49"},{"id" : "50","text" : "50"},{"id" : "51","text" : "51"},{"id" : "52","text" : "52"},
                           {"id" : "53","text" : "53"},{"id" : "54","text" : "54"},{"id" : "55","text" : "55"},{"id" : "56","text" : "56"},
                           {"id" : "56","text" : "56"},{"id" : "57","text" : "57"},{"id" : "58","text" : "58"},{"id" : "59","text" : "59"},
                           {"id" : "60","text" : "60"}]; 
    
    var purchaseId = $location.search().purchaseId;
    $http.post('purchaseOrder/view',purchaseId).success(function(result) {
        console.log(result);
        if(result.success == true){
            $scope.purchaseOrder=result.purchaseOrderBean;
//            $scope.voyage($scope.purchaseOrder.vesselId);
            $scope.calculateQty();
        }else{
            logger.logError("Error in edit");
        }
    });
    
    $scope.getvoyage=function(){
        $http.get('purchaseOrder/voyageList').success(function(response) {
            if(response.success == true){
                $scope.voyageList=response.voyageList;
            }else{
                logger.logError("Error in Voyage List");
            }
        })
        
         
       
    }
    $scope.getvoyage();
    $scope.getPhysicalSupplierValues=function(){
        $http.get('purchaseOrder/getPhysicalSupplierList').success(function(response) {
            if(response.success == true){
                $scope.physicalSupplierList=response.physicalSupplierList;
                console.log("$scope.physicalSupplierList:::::::::::::::");
                console.log($scope.physicalSupplierList);              
            }else{
                logger.logError("Error in Physical Supplier List");
            }
        })
    }
    $scope.getPhysicalSupplierValues();
    /**
     * auto suggest text box for 'physicalSupplier' field
     */
    $scope.fetchSelectedPhysicalSupplier = function($model,purchaseOrder){
        if($scope.physicalSupplierList.length>0){
            angular.forEach($scope.physicalSupplierList, function(key,index){
                if ($model === key.id){
                    purchaseOrder.physicalSupplier = key.id;    
                }else{
                    purchaseOrder.physicalSupplier=$model;
                }  
            })
              
            
        }else{
            purchaseOrder.physicalSupplier=$model;
        }
        return purchaseOrder.physicalSupplier;
      }
    
    $scope.addPhysicalSupplier = function(newPhysicalSupplierValue){
        if(newPhysicalSupplierValue!="" && newPhysicalSupplierValue!=undefined && newPhysicalSupplierValue!=null){
            $http.post('purchaseOrder/addPhysicalSupplier?newPhysicalSupplier='+newPhysicalSupplierValue).success(function(response) {
                if(response.success == true){
                    logger.logSuccess("Physical Supplier Updated Successfully");
                    $scope.getPhysicalSupplierValues();
                    $scope.purchaseOrder.physicalSupplier=newPhysicalSupplierValue;
                }else{
                    logger.logError("Physical Supplier Already Exists");
                }
            })
        }else{
            logger.logError("Please Enter Physical Supplier..!");
        }
       
    }
    
    $scope.calculateQty=function(qtySupplied,$index,row){
        var totalBunkerQty = 0;
        var totalBunkerValue = 0;
        var table= $scope.purchaseOrder.purchaseTable;
        for(var i=0;i<table.length;i++){
        if($scope.purchaseOrder.purchaseTable[i].bunkerId == "BT005" || $scope.purchaseOrder.purchaseTable[i].bunkerId == "BT006"|| $scope.purchaseOrder.purchaseTable[i].bunkerId == "BT004" || $scope.purchaseOrder.purchaseTable[i].bunkerId == "BT015"){
        if($scope.purchaseOrder.purchaseTable[i].amountUnit!=0 && $scope.purchaseOrder.purchaseTable[i].amountUnit!=""){
            $scope.purchaseOrder.purchaseTable[i].amount = parseFloat($scope.purchaseOrder.purchaseTable[i].amountUnit) * 1;
            totalBunkerValue=parseFloat(totalBunkerValue) + parseFloat($scope.purchaseOrder.purchaseTable[i].amount);
        }
    } else if($scope.purchaseOrder.purchaseTable[i].bunkerId == "BT013"){
        if($scope.purchaseOrder.purchaseTable[i].amountUnit!=0 && $scope.purchaseOrder.purchaseTable[i].amountUnit!=""){
            $scope.purchaseOrder.purchaseTable[i].amount = parseFloat($scope.purchaseOrder.purchaseTable[i].amountUnit) * 1;
            totalBunkerValue=parseFloat(totalBunkerValue) - parseFloat(Math.abs($scope.purchaseOrder.purchaseTable[i].amount));
        }
    } else{
        if($scope.purchaseOrder.purchaseTable[i].qtySupplied!=0 && $scope.purchaseOrder.purchaseTable[i].qtySupplied!=""){
            totalBunkerQty = parseFloat(totalBunkerQty) + parseFloat($scope.purchaseOrder.purchaseTable[i].qtySupplied);
            
               $scope.purchaseOrder.purchaseTable[i].amount = (parseFloat($scope.purchaseOrder.purchaseTable[i].qtySupplied) * parseFloat($scope.purchaseOrder.purchaseTable[i].amountUnit)).toFixed(3);
            totalBunkerValue=parseFloat(totalBunkerValue) + parseFloat($scope.purchaseOrder.purchaseTable[i].amount);
        }else{
            $scope.purchaseOrder.purchaseTable[i].amount=0;
        }  
    }
       
    $scope.purchaseOrder.totalBunkerQty=parseFloat(totalBunkerQty);
    $scope.purchaseOrder.totalBunkerValue=parseFloat(totalBunkerValue).toFixed(3);
        }
         
    }
    
    $scope.update=function(purchaseOrderForm,purchaseOrder){
        debugger;
        var nomEmpty, supEmpty;
        $scope.purchaseOrder.nominationDate = $('#nominationDate').val();
        $scope.purchaseOrder.supplierDate = $('#supplierDate').val();
        angular.forEach($scope.purchaseOrder.purchaseTable, function(row, index) {
            if (row.typeOfFuel == 'FO BARGING FEE' && (row.bunkerId == '' ||row.bunkerId == null)) {
                row.bunkerId = "BT005";
            }else if(row.typeOfFuel == 'GO BARGING FEE' && (row.bunkerId == '' ||row.bunkerId == null)){
                row.bunkerId = 'BT006';
            } else if(row.typeOfFuel == 'Barging Fee' && (row.bunkerId == '' ||row.bunkerId == null)){
                row.bunkerId = 'BT015';
            }         
            if (row.qtyNominated == null || row.qtyNominated == '' || row.qtyNominated == undefined || row.qtyNominated == 0 || row.qtyNominated < 0) {
                nomEmpty = false;
            } else {
                nomEmpty = true;
            }
            if (row.qtySupplied == null || row.qtySupplied == '' || row.qtySupplied == undefined || row.qtySupplied == 0 || row.qtySupplied < 0) {
                supEmpty = false;
            } else {
                supEmpty = true;
            }
        });
        console.log($scope.purchaseOrder);
        if (!nomEmpty) {
            logger.logError("Please check Nomination Quantity it is zero!");            
        } else if (!supEmpty) {
            logger.logError("Please check Delivered Quantity it is zero!");
        } else if(nomEmpty && supEmpty){
            $http.post('purchaseOrder/update',$scope.purchaseOrder).success(function(response) {
                if(response.success == true){
                    logger.logSuccess("Purchase Order Updated Successfully");
                    $scope.cancel();
                }else{
                    logger.logError("Error in Voyage List");
                }
            })
        } else{
            logger.logError("Error in updation");
        }
    }
    
    $scope.reset=function(){
        $http.post('purchaseOrder/edit',purchaseId).success(function(result) {
            console.log(result);
            if(result.success == true){
                $scope.purchaseOrder=result.purchaseOrderBean;
            }else{
                logger.logError("Error in edit");
            }
        });
    }
    
    $scope.printPurchaseOrder = function(purchaseOrderNo){
        var url = 'purchaseOrder/print?purchaseOrderNo=' + purchaseOrderNo;
        var wnd = $window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
        wnd.print();   
     }
    
    //$scope.fuelType = ['FO BARGING FEE','GO BARGING FEE','Credit Note'];
    $scope.fuelType = ['Barging Fee','GO BARGING FEE','Credit Note','Miscellaneous'];
    $scope.addRowCnt = 0;
    $scope.Fo = 'N';$scope.Bo = 'N';$scope.cN = 'N';$scope.misC = 'N';
    
    $scope.addRow = function(credittables) {
        var len = credittables.length;        
        angular.forEach( credittables, function( row, index ) {
            if ( row.typeOfFuel == 'FO BARGING FEE' ) {
                $scope.Fo = 'Y';
            } else if ( row.typeOfFuel == 'GO BARGING FEE' ) {
                $scope.Bo = 'Y';
            } else if ( row.typeOfFuel == 'Barging Fee' ) {
                $scope.Bo = 'Y';
            } else if ( row.typeOfFuel == 'Credit Note' ) {
                $scope.cN = 'Y';
            } else if ( row.typeOfFuel == 'Credit Note' ) {
                $scope.misC = 'Y';
            }
        });
        if($scope.addRowCnt < 2 && ($scope.Fo == 'N' || $scope.Bo == 'N')){
           
/*            if ($scope.Fo == 'N' && !( 'FO BARGING FEE' in $scope.fuelType )) {
                $scope.fuelType.push('FO BARGING FEE');
            }if($scope.Bo == 'N' && !( 'GO BARGING FEE' in $scope.fuelType )){
                $scope.fuelType.push('GO BARGING FEE');
            }*/
            
            var table = {
                    section:'',
                    typeOfFuel:'',
                    qtyReq:0,
                    grade:'-',
                    amountUnit:'',
                    bunkerId:'',
                    qtySupplied:0,
                    marketRateDtl:0,
					bwPlattsPort : '',
                    amount:'',
                    tableAdd:'Y'
                 };
            table.siNo = len+1;
            credittables.push(table);
            $scope.addRowCnt = $scope.addRowCnt + 1;
        }
    };
    var list = [];
    $scope.removeRow = function(credittables) {
        debugger;        
        $scope.tablerow = [];
        $scope.fulerow = [];
        angular.forEach(credittables, function(row, index) {
            var check = row.section;
            console.log(index);
            if (check == undefined || check == "" || row.typeOfFuel == 'Fuel Oil' || row.typeOfFuel == 'Gas Oil') {
                $scope.tablerow.push(row);
            } else {
                    list.push(index);
/*                    if (row.typeOfFuel == 'FO BARGING FEE') {
                        $scope.Fo = 'N'; $scope.fulerow = ['GO BARGING FEE'];
                    }else if(row.typeOfFuel == 'GO BARGING FEE'){
                        $scope.Bo = 'N'; $scope.fulerow = ['FO BARGING FEE'];
                    } */
                    if($scope.addRowCnt > 0)
                         $scope.addRowCnt = $scope.addRowCnt - 1;
            }
        });
        $scope.purchaseOrder.purchaseTable = $scope.tablerow;
        //$scope.fuelType = $scope.fulerow;
    };
    
    $scope.calculateTotalAmt = function(rowObj,qtySupplied,$index,row){
        rowObj.amount = rowObj.amountUnit;
        
        var totalBunkerQty = 0;
        var totalBunkerValue = 0;
        var table= $scope.purchaseOrder.purchaseTable;
        
        for(var i=0;i<table.length;i++){
            

            if($scope.purchaseOrder.purchaseTable[i].bunkerId == "BT005" || $scope.purchaseOrder.purchaseTable[i].bunkerId == "BT006"|| $scope.purchaseOrder.purchaseTable[i].bunkerId == "BT004" || $scope.purchaseOrder.purchaseTable[i].bunkerId == "BT015"){
                $scope.purchaseOrder.purchaseTable[i].amount = parseFloat($scope.purchaseOrder.purchaseTable[i].amountUnit) * 1;
                totalBunkerValue=parseFloat(totalBunkerValue) + parseFloat($scope.purchaseOrder.purchaseTable[i].amount);
            }else{
                if($scope.purchaseOrder.purchaseTable[i].qtySupplied!=0 && $scope.purchaseOrder.purchaseTable[i].qtySupplied!=""){
                    totalBunkerQty = parseFloat(totalBunkerQty) + parseFloat($scope.purchaseOrder.purchaseTable[i].qtySupplied);
                    
                       $scope.purchaseOrder.purchaseTable[i].amount = (parseFloat($scope.purchaseOrder.purchaseTable[i].qtySupplied) * parseFloat($scope.purchaseOrder.purchaseTable[i].amountUnit)).toFixed(3);
                    totalBunkerValue=parseFloat(totalBunkerValue) + parseFloat($scope.purchaseOrder.purchaseTable[i].amount);
                }
            }
               
            $scope.purchaseOrder.totalBunkerQty=parseFloat(totalBunkerQty);
            $scope.purchaseOrder.totalBunkerValue=parseFloat(totalBunkerValue).toFixed(3);
        
        }
    };
    
    
    $scope.setbunkerid = function(rowObj){
        if(rowObj == "FO BARGING FEE"){
            rowObj.bunkerId = "BT005";
        } else if (rowObj == "GO BARGING FEE") {
            rowObj.bunkerId = "BT006";
        } else if (rowObj == "Barging Fee") {
            rowObj.bunkerId = "BT015";
        } else if (rowObj == "Credit Note") {
            rowObj.bunkerId = "BT013";
        } else if (rowObj == "Miscellaneous") {
            rowObj.bunkerId = "BT004";
        }
    };
    
    $scope.$watch('purchaseOrder.purchaseTable.typeOfFuel',function(newValue, oldValue){
        angular.forEach($scope.purchaseOrder.purchaseTable, function(row, index) {
             if(newValue == row.typeOfFuel){
                 row.typeOfFuel = '';
             }
        });
    });
    
})