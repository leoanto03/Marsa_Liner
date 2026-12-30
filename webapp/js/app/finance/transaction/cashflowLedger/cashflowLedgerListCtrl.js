'use strict';

app.controller('cashflowLedgerCtrl', function($scope, $rootScope, $http,
        $location, logger, utilsService, ngDialog, $state, sharedProperties,
        $window, $stateParams) {

    $scope.dataLoopCount = 0;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.updatedData = [];
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    
    
    
     //model
    $scope.cashflowLedgerlist ={
            fdate : '',
            vendorCode : '',
            to  : '',
            
            
    };

    $scope.add = function() {
        $state.go('app.finance.transaction.cashflowLedger-add');
    };
    
    //selectivity for Supplier
    $scope.localtionList=[];
    $scope.test1=function(){
        $http.get('app/cashflowledger/supplier').success(function(datas) {
            
            $scope.localtionList = datas.selectivitybean1;  
        }).error(function(data) {
            logger.logError("Unable to fetch");
        });
        
     
    }
    $scope.test1();  
    
    $scope.searchCash=function(cashflowLedgerlist){
        console.log(cashflowLedgerlist);
        var vendorCode = $scope.cashflowLedgerlist.vendorCode;
        var fromdate = $scope.cashflowLedgerlist.fdate;
        var todate = $scope.cashflowLedgerlist.to;
        
        if(todate == undefined){
            todate = '';
        }
        if(fromdate ==  undefined){
            fromdate = '';
        }
        
        $http.get('app/cashflowledger/searchList?fromdate=' +fromdate +'&todate=' + todate + '&vendorCode=' + vendorCode).success(function(datas) {
            
            
            if(datas.list.length > 0){
                $scope.rowCollection = datas.list;
            }else {
                $scope.rowCollection = [];
                logger.logError("No Record Found");
            }
        }).error(function(data) {
            logger.logError("Unable to fetch");
        });
    }
    
    $scope.exportExcelCash=function(cashflowLedgerlist){
        console.log(cashflowLedgerlist);
        var vendorCode = $scope.cashflowLedgerlist.vendorCode;
        var fromdate = $scope.cashflowLedgerlist.fdate;
        var todate = $scope.cashflowLedgerlist.to;
        
        if(todate == undefined){
            todate = '';
        }
        if(fromdate ==  undefined){
            fromdate = '';
        }
        
        $http.post('app/cashflowledger/exportExcelCash?fromdate=' +fromdate +'&todate=' + todate + '&vendorCode=' + vendorCode).success(function(datas) {
            
            if(datas.filePath != null){
                $scope.fileUrl = datas.filePath;                    
                $scope.downloadFilePath = datas.filePath.split("/");                
                $scope.actualLength=$scope.downloadFilePath.length;             
                $scope.fileLength=$scope.actualLength - 1;              
                $scope.downloadFile = $scope.downloadFilePath[$scope.fileLength];
                console.log($scope.downloadFile)
                
                logger.logSuccess("Exported successfully!");
                 $('#cashflowledger').attr('href','filePath/' +$scope.downloadFile);
                $("#cashflowledger").bind('click', function() {
                   });
                   $('#cashflowledger').simulateClick('click');
                }
        }).error(function(data) {
            logger.logError("Unable to fetch");
        });
    }
    
    $.fn.simulateClick = function() {
        return this.each(function() {
            if ('createEvent' in document) {
                var doc = this.ownerDocument, evt = doc
                        .createEvent('MouseEvents');
                evt.initMouseEvent('click', true, true, doc.defaultView, 1, 0,
                        0, 0, 0, false, false, false, false, 0, null);
                this.dispatchEvent(evt);
            } else {
                this.click(); // IE
            }
        });
    }

    $http.get('app/cashflowledger/list').success(
            function(datas) {
                console.log(datas);
                $scope.rowCollection = datas.list;

            }).error(function(datas) {
    });

    $scope.editRow = function(rowid) {
        $location.url('/transaction/cashflowLedger/edit?rowid=' + rowid);
    }

    $scope.deleteRow = function(rowid) {

        ngDialog.openConfirm().then(function() {
            var myURL = 'app/cashflowledger/delete';
            $http({
                method : 'post',
                url : myURL,
                data : rowid,
            }).success(function(data) {
                if (data == true) {
                    logger.logSuccess("Deleted Successfully");
                    $state.reload();
                } else {
                    logger.logError("Error in deleting Record!");
                }
            }).error(function(data) {
                logger.logSuccess("Error in Delete!");
            });
        });

    };
    
    
    
    $scope.view = function(rowid) {
        $location.url('/transaction/cashflowLedger/view?rowid='+rowid); 
     }
    
        
    
});
