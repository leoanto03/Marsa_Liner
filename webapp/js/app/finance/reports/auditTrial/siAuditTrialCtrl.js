
    'use strict';
    app.factory('INVOICE', function($http, $q, logger) {
        var INVOICE = new Object();
        INVOICE.getInvoiceList = function(obj){
            var invoiceData=$q.defer();
            $http.post('report/auditTrial/singleInvoice/invoiceList', obj).success(function(resultBean) {
            if (resultBean.success = true) {
                invoiceData.resolve(resultBean);
            } else {
                logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        return invoiceData.promise;
    }
        return INVOICE;

    })
   app.controller('siAuditTrialCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService, INVOICE, $state, sharedProperties) {
        $scope.invoiceList=[];
        $scope.rowCollection = [];
        $scope.customerList=[];
        $scope.invoice = {   
                customerCode:'',
                fromDate : '',
                toDate:''
        };
        $scope.search=function(){
	 if($scope.invoice.customerCode != undefined && $scope.invoice.customerCode != ''){
            $scope.rowCollection = [];
            $scope.tempList = INVOICE.getInvoiceList($scope.invoice);
            $scope.tempList.then(function(data) {
                console.log(data)
                $scope.invoiceList=data.singleInvoiceList;
                $scope.rowCollection = [];
                $scope.rowCollection = $scope.rowCollection.concat($scope.invoiceList);
            })
             } else {
	logger.logError("Please select Employee Name!..");
}
        }
        $scope.getCustomerList=function(){
            $http.post('report/auditTrial/singleInvoice/employeeList').success(function(data) {
               $scope.customerList=data.customerList;
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        }
        $scope.getCustomerList();
        $scope.exportData = function(contInvoice) {
	 if($scope.invoice.customerCode != undefined && $scope.invoice.customerCode != ''){
            $http.post('report/auditTrial/singleInvoice/viewExcel',$scope.invoice).success(function(data) {
                $("#tbPdfExport").bind('click', function () {
                  //  alert('clicked');
                    
                 });
                $('#tbPdfExport').simulateClick('click');
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
               } else {
	logger.logError("Please select Employee Name!..");
}
          
        }
        $.fn.simulateClick = function() {
            return this.each(function() {
        if('createEvent' in document) {
            var doc = this.ownerDocument,
                evt = doc.createEvent('MouseEvents');
            evt.initMouseEvent('click', true, true, doc.defaultView, 1, 0, 0, 0, 0, false, false, false, false, 0, null);
            this.dispatchEvent(evt);
        } else {
            this.click(); // IE
        }
        });
        }
   });
    
    