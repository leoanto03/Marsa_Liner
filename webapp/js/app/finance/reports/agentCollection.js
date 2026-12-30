'use strict';
app.controller('agentCollectionCtrl', function($templateCache, $scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $sce, $filter) {

    $('#tb_fromDate').datetimepicker({
        format : 'DD/MM/YYYY'
    });
    
    $('#tb_toDate').datetimepicker({
        format : 'DD/MM/YYYY'
    });
    
    
    $('#tb_week').datetimepicker({
        format : 'DD/MM/YYYY',
        calendarWeeks: true
    });

    $scope.agentCollection = {
            companyCode: 'C0001',
            fromDate: '',
            toDate: '',
            mloCode: '',
            invoice: '',
            docNo: '',
            docDate: '',
            recNo: '',
            recDt: '',
            chqNo: '',
            chqDt: '',
            localAmt:'',
            usdAmt :'',
            postedBy:''
    };

    
    $scope.formreset = function() {
        $scope.agentCollection = {};
    };
  //  $scope.pageCounters = [ 10,15, 25, 50, 75, 100, 125,150 ];
    $scope.index=[];
    $scope.checked = [];
    var index="";
    $scope.itemsByPage = 150;
    $scope.hideUploadIcon=true;
    $scope.hideDeleteIcon=true;
    
    $scope.dataLoopCount = 0;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.rowCollection = [];
    $scope.rowCollectionAg = [];

    $scope.displayedCollection = [];
    $scope.displayedCollectionAg = [];


    $scope.subGroupList = [];
    $scope.companyList = [];
    $scope.mloList = [];
    $scope.invoiceList = [];
    
    $scope.getDropDownList = function() {
      
       /* 
        $http.get('app/accountSettledInvoiceController/getCompanyList').success(function(data) {
            $scope.companyList = data;
        }).error(function(data) {
        });*/
        
        $http.get('app/accountSettledInvoiceController/getUserList').success(function(data) {
            debugger;
            $scope.userList=data;
        }).error(function(data) {
        });
        
        $http.get('app/usermaster/getCompanyList?formCode='+$('#form_code_id').val()).success(function(data) {
            $scope.companyList=data;
        }).error(function(data) {
        });
        
        $http.get('app/cashbankreceipt/getAgentHdrList').success(function(datas) {
            $scope.mloList = datas;
            }).error(function(datas) {
        });
        
        $http.get('app/accountSettledInvoiceController/getInvoiceList').success(function(data) {
            debugger;
            $scope.invoiceList = data;
        }).error(function(data) {
        });
        
//        $http.get('app/accountSettledInvoiceController/getMloList').success(function(data) {
//            debugger;
//            $scope.mloList = data;
//        }).error(function(data) {
//        });
        
        
        $scope.$watch('agentCollection.mloCode',function(newValue,oldValue){
            console.log(newValue);
            if(newValue != null && newValue != undefined)
                {
                $http.get('app/accountSettledInvoiceController/getInvoiceListForMlo?mloCode='+newValue).success(function(datas) {
                    
                    debugger;
                    $scope.invoiceList = datas;
                }).error(function(data) {

                });
                }
        });
    };
        

    
    $scope.getDropDownList();
    
    $scope.isViewAg=false;

    
    $scope.ViewaccountSettledInvoicesReport = function(){
        debugger;
        $scope.rowCollection =[];
        $scope.agentCollection.fromDate = $('#fromDate').val();
        $scope.agentCollection.toDate = $('#toDate').val();
        if( $scope.agentCollection.companyCode !=''){
            
            $http.post('app/accountSettledInvoiceController/getAccountSettledInvoiceReport', $scope.agentCollection).success(function(data) {
                console.log("data??????>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>");
                console.log(data.accountSettledInvoiceList[0]);
                 if (data.success == true) {
                    $scope.rowCollection = $scope.rowCollection.concat(data.accountSettledInvoiceList);
                    if(data.accountSettledInvoiceList.length==0){
                        logger.logError("No Records Found!...");
                    }
                }else{
                    logger.logError("Some errors occured.Please try again!...");
                } 
                
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        }else{
            if($scope.agentCollection.companyCode ==null || $scope.agentCollection.companyCode ==undefined ||$scope.agentCollection.companyCode ==''){
                logger.logError("Please select Company");
            }
                
        }
    };
    
    $scope.ViewaccountSettledInvoicesReportag = function(){
        debugger;
        $scope.isViewAg=true;
        $scope.rowCollectionAg =[];
        $scope.agentCollection.fromDate = $('#fromDate').val();
        $scope.agentCollection.toDate = $('#toDate').val();
        if( $scope.agentCollection.companyCode !=''){
            
            $http.post('app/accountSettledInvoiceController/getAccountSettledInvoiceReportag', $scope.agentCollection).success(function(data) {
                console.log("data??????>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>");
                console.log(data.accountSettledInvoiceListAg[0]);
                 if (data.success == true) {
                    $scope.rowCollectionAg = $scope.rowCollectionAg.concat(data.accountSettledInvoiceListAg);
                    if(data.accountSettledInvoiceListAg.length==0){
                        logger.logError("No Records Found!...");
                    }
                }else{
                    logger.logError("Some errors occured.Please try again!...");
                } 
                
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        }else{
            if($scope.agentCollection.companyCode ==null || $scope.agentCollection.companyCode ==undefined ||$scope.agentCollection.companyCode ==''){
                logger.logError("Please select Company");
            }
                
        }
    };
    
 
 
    
    $scope.exportaccountSettledInvoicesExcelag = function(){
        $scope.agentCollection.fromDate = $('#fromDate').val();
        $scope.agentCollection.toDate = $('#toDate').val();
        if( $scope.agentCollection.companyCode !=''){
            
            $http.post('app/accountSettledInvoiceController/excelExportag', $scope.agentCollection).success(function(data) {
                console.log(data);
                if (data.success == true) {
                    $("#AgentCollectionExport").bind('click', function() {
                    });
                    $('#AgentCollectionExport').simulateClick('click');
                    logger.logSuccess("Exported successfully!");
                }else{
                    logger.logError("Failed to Export!..");
                }
                
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        }else{
            if($scope.agentCollection.companyCode ==null || $scope.agentCollection.companyCode ==undefined ||$scope.agentCollection.companyCode ==''){
                logger.logError("Please select Company");
            } 
                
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


