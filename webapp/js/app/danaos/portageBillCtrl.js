'use strict';
app.controller('portagebillCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, $window,$state,sharedProperties) {
    
    
    $scope.pageCounters = [14, 16, 17, 18, 150, 500, 1000 ];

    $scope.offsetCount = 0;
    $scope.limitCount = 1000;

    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.lpoData={
            lpoNo:'',
            lpoDate:'',
            vessel:'',
            department:'',
            delivery:'',
            duedate:'',
            deliverydate:'',
            suplier:''
    }
    $scope.hideUploadIcon=true;
    $scope.hideAddIcon=true;
    $scope.hideEditIcon=true;
    
    $scope.getlist=function(){
        var url = 'app/portagebill/list?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
        $http.get(url).success(function(data) {
            console.log("portage bill");
            console.log(data);
            
          
            if (data.success == true && !utilsService.isUndefinedOrNull(data.lpoList)) {
                console.log("portage bill");
                console.log(data);
                 $scope.rowCollection = $scope.rowCollection.concat(data.lpoList);
             }
        })
    }
   $scope.getlist();
   
   
   $scope.viewApprove = function(lpoNo) {
       $location.path("/portagebill/view/"+lpoNo+"/approve");
   };
   
   $scope.printJournalVoucherDiv = function(journalNo){
       var url = 'app/journalVoucher/print?journalNo=' + journalNo;
       var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
       wnd.print();   
    }
   
})


app.controller('portagebillViewCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, $window,$state,sharedProperties,$stateParams) {
    var path = $location.path();
    
    var splitPath = path.split("/");
    var selectedpath= splitPath[splitPath.length - 1];  

    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    
    $scope.lpoData={
            lpoNo:'',
            lpoDate:'',
            vessel:'',
            department:'',
            delivery:'',
            estdate:'',
            duedate:'',
            deliverydate:'',
            suplier:'',
            payment:'',
            ename:'',
            tnumber:'',
            vendor:'',
            vendorAddress:'',
            reference:'',
            designation:'',
            email:'',
            agent:'',
            agentAddress:'',
            item:'',
            product:'',
            unitPrice:'',
            cost:'',
            totalcost:'',
            netdiscount:'',
            netdiscountToal:'',
            discountPercent:'',
            migratedLpoDate:''
    };
    $scope.danaosToSimaMigration = {
            lpoCode : '',
            lpoDate : '',
            documentNo : '',
            vesselName : '',
            orderPort : '',
            department : '',
            supplier : '',
            currency : '',
            exchangeRate : 0.0,
            lpoCheck : false,
            invoiceCode:'',
            invoiceDate:'',
            invoiceDocumentNo:'',
            invoiceOrderCode:'',
            invoiceVessel:'',
            deliveryPort:'',
            invoiceDepartment:'',
            invoiceSupplier:'',
            invoiceCurrency:'',
            invoiceExchangeRate:0.0,
            invoiceCheck:false,
            migratedLpoDate:''
            
    };
    
    $('#dsm_migratedLpoDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime: false
    });
    
    
    var lpoNo=$stateParams.lpoNo;
    $scope.operation=$stateParams.operation;
    $scope.cancel = function() {
        $location.path("/danaosToSimaMigration/list");
    };
 
    $scope.viewApprove = function(lpoNo) {
        $http.post('app/portagebill/view',lpoNo).success(function(result) {
            console.log("resultttt");
            console.log(result)
            $scope.lpoData.lpoNo=result.lpoNo;
            $scope.lpoData.vessel=result.vessel;
            $scope.lpoData.delivery=result.delivery;
            $scope.lpoData.estdate=result.estdate;
            $scope.lpoData.ename=result.ename;
            $scope.lpoData.vendor=result.vendor;
            $scope.lpoData.vendorAddress=result.vendorAddress;
            $scope.lpoData.lpoDate=result.lpoDate;
            $scope.lpoData.designation=result.designation;
            $scope.lpoData.reference=result.reference;
            $scope.lpoData.department=result.department;
            $scope.lpoData.duedate=result.duedate;
            $scope.lpoData.discountPercent=result.discountPercent;

            $scope.lpoData.totalcost=result.totalcost;
           // $scope.lpoData.payment=result. $scope.lpoData.
            $scope.lpoData.designation=result.payment;
            $scope.lpoData.email=result.email;
            $scope.lpoData.agent=result.agent;
            $scope.lpoData.agentAddress=result.agentAddress;
            $scope.lpoData.netdiscount=result.netdiscount;
            $scope.lpoData.netdiscountToal=result.netdiscountToal;
            $scope.rowCollection = $scope.rowCollection.concat(result.lDetaillpo);
            
            $scope.danaosToSimaMigration.lpoCode=result.lpoNo;
            $scope.danaosToSimaMigration.lpoDate=result.lpoDate;
            $scope.danaosToSimaMigration.department=result.department;
            $scope.danaosToSimaMigration.supplier=result.vendor;
        })
    };
            $http.post('app/portagebill/view',lpoNo).success(function(result) {
                console.log("resultttt");
                console.log(result)
                $scope.lpoData.lpoNo=result.lpoNo;
                $scope.lpoData.migratedLpoDate=result.migratedLpoDate;
                $scope.lpoData.vessel=result.vessel;
                $scope.lpoData.delivery=result.delivery;
                $scope.lpoData.estdate=result.estdate;
                $scope.lpoData.ename=result.ename;
                $scope.lpoData.vendor=result.vendor;
                $scope.lpoData.vendorAddress=result.vendorAddress;
                $scope.lpoData.lpoDate=result.lpoDate;
                $scope.lpoData.designation=result.designation;
                $scope.lpoData.reference=result.reference;
                $scope.lpoData.department=result.department;
                $scope.lpoData.duedate=result.duedate;
                $scope.lpoData.discountPercent=result.discountPercent;

                $scope.lpoData.totalcost=result.totalcost;
               // $scope.lpoData.payment=result. $scope.lpoData.
                $scope.lpoData.designation=result.payment;
                $scope.lpoData.email=result.email;
                $scope.lpoData.agent=result.agent;
                $scope.lpoData.agentAddress=result.agentAddress;
                $scope.lpoData.netdiscount=result.netdiscount;
                $scope.lpoData.netdiscountToal=result.netdiscountToal;
                $scope.rowCollection = $scope.rowCollection.concat(result.lDetaillpo);
                
                $scope.danaosToSimaMigration.lpoCode=result.lpoNo;
                $scope.danaosToSimaMigration.lpoDate=result.lpoDate;
                $scope.danaosToSimaMigration.department=result.department;
                $scope.danaosToSimaMigration.supplier=result.vendor;
            })
            $scope.approvePortageBill = function(){
                debugger;
                var migratedLpoDate=$('#migratedLpoDate').val();    
                
                if(migratedLpoDate==null || migratedLpoDate==''){
                    logger.logError("Please select Portage Bill date");
                }else{
                    $scope.danaosToSimaMigration.migratedLpoDate=migratedLpoDate;
                $http.post('app/portagebill/savePortageBill', $scope.danaosToSimaMigration).success(function(result) {
                    console.log(result);
                   if (result.success) {
                        logger.logSuccess("Portage Bill approved successfully!");
                        $location.path("/portagebill/list");             
                    }else{
                        logger.logError(result.message);
                       
                    }
                }).error(function(result) {
                    console.log("data" + result);
                });             
            }
            }
            
    $scope.cancel = function() {
        $location.path("/portagebill/list");
    };

   
/*$http.post('app/portagebill/view',lpoNo).success(function(result) {
    console.log("resultttt");
    console.log(result)
    $scope.lpoData.lpoNo=result.lpoNo;
    $scope.lpoData.vessel=result.vessel;
    $scope.lpoData.delivery=result.delivery;
    $scope.lpoData.estdate=result.estdate;
    $scope.lpoData.ename=result.ename;
    $scope.lpoData.vendor=result.vendor;
    $scope.lpoData.vendorAddress=result.vendorAddress;
    $scope.lpoData.lpoDate=result.lpoDate;
    $scope.lpoData.designation=result.designation;
    $scope.lpoData.reference=result.reference;
    $scope.lpoData.department=result.department;
    $scope.lpoData.duedate=result.duedate;
    $scope.lpoData.totalcost=result.totalcost;
   // $scope.lpoData.payment=result. $scope.lpoData.
    $scope.lpoData.designation=result.payment;
    $scope.lpoData.email=result.email;
    $scope.lpoData.agent=result.agent;
    $scope.lpoData.agentAddress=result.agentAddress;
    $scope.lpoData.netdiscount=result.netdiscount;
    $scope.lpoData.netdiscountToal=result.netdiscountToal;
    $scope.rowCollection = $scope.rowCollection.concat(result.lDetaillpo);
   
   
})*/
})


