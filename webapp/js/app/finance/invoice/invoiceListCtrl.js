'use strict';
app.controller('invoiceListCtrl', function($scope,$filter, $timeout, $rootScope, $http, $location, logger, $log, ngDialog, 
        
        utilsService, $injector, sharedProperties, toaster,$stateParams) {

            $scope.invoiceDraft ={
            
                invoiceType : '',
                voucherNo:'',
                accthead:'',
                invoiceNo:'',
                localAmount:'',
                usdAmount:'',
                invoiceAmount:'',
                allotedDate:'',
                allotedBy:'',
                partyName:'',
                particulars :'',
                particulars1:'',
                formdate:'',
                todate:'',
                    
            }
            
//list
    
    $scope.salesTypeList = [];
     $scope.salesType = function() {
          var data = {};
            data["id"] = "1";
            data["text"] = "Single Invoice";
            $scope.salesTypeList.push(data);
          
        var data = {};
        data["id"] = "2";
        data["text"] = "Purchase Invoice";
        $scope.salesTypeList.push(data);
        
        var data = {};
        data["id"] = "3";
        data["text"] = "Purchase Credit note";
        $scope.salesTypeList.push(data);
        
        var data = {};
        data["id"] = "4";
        data["text"] = "Voyage Provisional allocation";
        $scope.salesTypeList.push(data);
        
        var data = {};
        data["id"] = "5";
        data["text"] = "General Invoice";
        $scope.salesTypeList.push(data);
        
        var data = {};
        data["id"] = "6";
        data["text"] = "Credit note";
        $scope.salesTypeList.push(data);
        
        var data = {};
        data["id"] = "7";
        data["text"] = "Debit note";
        $scope.salesTypeList.push(data);
        
        var data = {};
        data["id"] = "8";
        data["text"] = "PHC Invoice";
        $scope.salesTypeList.push(data);
        
        var data = {};
        data["id"] = "9";
        data["text"] = "Safeen Invoice";
        $scope.salesTypeList.push(data);
        
        var data = {};
        data["id"] = "10";
        data["text"] = "Singapore Safeen Invoice";
        $scope.salesTypeList.push(data);
        
    };
    $scope.salesType();
    
    $scope.details1 = false; 
    $scope.details2 = false; 
    
    $scope.getSearchList=function(invoiceType){
         $http.post('app/userList/searchlist',invoiceType).success(function(data) {
              if (data.success == true) {
                     $scope.rowCollection  = data.listBean;
                     $scope.details1 = true;   
                     $scope.details2 = false;   

                    console.log(data);
             } else {
                     logger.logError("No data found!");
               }
           }).error(function(data) {
               console.log("result" + data);
           });
//          $scope.getSearchList();
   
           
        
    };

    
    $scope.getList=function(invoiceType){
        if(invoiceType.particulars!=''){
            
        
         $http.post('app/userList/gllist',invoiceType).success(function(data) {
              if (data.success == true) {
                 $scope.rowCollection1  = data.gllistBean;
                 $scope.details2 = true; 
                 $scope.details1 = false;   


                    console.log(data);
            } else {
                    logger.logError("No data found!");
              }
          }).error(function(data) {
              console.log("result" + data);
          });
        }
        else
            {
            logger.logError("Please fill Particulars....");

            
            }
//          $scope.getSearchList();
  
       
        
    };
    
    $scope.getList1=function(invoiceType){
        var check=invoiceType.particulars1.length;
       
        if(invoiceType.particulars1!='' && invoiceType.formdate!='' && invoiceType.todate!='' ){
            if(check>3){
        
         $http.post('app/userList/gllist1',invoiceType).success(function(data) {
              if (data.success == true) {
                 $scope.rowCollection1  = data.gllistBean;
                 $scope.details2 = false; 
                 $scope.details1 = false;   
                 $scope.details3 = true;

                    console.log(data);
            } else {
                    logger.logError("No data found!");
              }
          }).error(function(data) {
              console.log("result" + data);
          });
        }
        else
            {
            logger.logError("Please enter more than 3 Charcters/Numbers to search");

            }
        }else{
            logger.logError("Please fill GLdatas,From date & To date....");

        }
  
       
        
    };
    

    $scope.exportExcel = function(){
        if($scope.invoiceDraft.particulars!=''){

         $http.post('app/userList/excel',$scope.invoiceDraft).success(function(response) {

                    if(response){
                        ;
                        $("#customerExport").bind('click', function() {
                        });
                        $('#customerExport').simulateClick('click');
                        logger.logSuccess("Exported successfully!");
                    }else{
                        logger.logError("Failed to export");
                    }
                    
                }).error(function(response) {
                    logger.logError("Error Please Try Again");
                });
        }
        else
            {
            logger.logError("Please fill Particulars....");

            
            }
        }
    
    $scope.exportExcel1 = function(){
        var check=$scope.invoiceDraft.particulars1.length;
        if($scope.invoiceDraft.particulars1!='' && $scope.invoiceDraft.formdate!='' && $scope.invoiceDraft.todate!='' ){
if(check>3){

         $http.post('app/userList/excel1',$scope.invoiceDraft).success(function(response) {

                    if(response){
                        ;
                        $("#customerExport").bind('click', function() {
                        });
                        $('#customerExport').simulateClick('click');
                        logger.logSuccess("Exported successfully!");
                    }else{
                        logger.logError("Failed to export");
                    }
                    
                }).error(function(response) {
                    logger.logError("Error Please Try Again");
                });
        }
        else
            {
            logger.logError("Please enter more than 3 Charcters/Numbers to search");
            }
}else{
    logger.logError("Please fill GLdatas,From date & To date....");

}
        }
    $.fn.simulateClick = function() {
            return this.each(function() {
                if ('createEvent' in document) {
                    var doc = this.ownerDocument, evt = doc.createEvent('MouseEvents');
                    evt.initMouseEvent('click', true, true, doc.defaultView, 1, 0, 0, 0, 0, false, false, false, false, 0, null);
                    this.dispatchEvent(evt);
                } else {
                    this.click(); // IE
                }
            });
        }
    
});
