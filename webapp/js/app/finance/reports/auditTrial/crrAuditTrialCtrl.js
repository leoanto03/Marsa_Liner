
    'use strict';
    app.factory('CRRTr', function($http, $q, logger) {
        var CRRTr = new Object();
        CRRTr.getCustomerList = function(){
            var serviceData=$q.defer();
            $http.post('report/auditTrial/quotation/employeeList').success(function(resultBean){
                if (resultBean.success = true) {
                    serviceData.resolve(resultBean);
                } else {
                    logger.logError("Error Please Try Again");
                } 
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
            return serviceData.promise;
        }
        CRRTr.getQuotationList = function(obj){
            var quotationData=$q.defer();
            $http.post('report/auditTrial/quotation/crrList', obj).success(function(resultBean) {
            if (resultBean.success = true) {
                quotationData.resolve(resultBean);
            } else {
                logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        return quotationData.promise;
    }
        return CRRTr;

    })
   app.controller('crrAuditTrialCtrl', function($scope, $timeout,$rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService, CRRTr, $state, sharedProperties) {
        $scope.customerList=[];
        $scope.quotationList=[];
        $scope.rowCollection = [];
        $scope.quotation = {           
                customerCode : '',
                fromDate : '',
                toDate:'',
                type:''
        };
        $("#employee").multiselect({
            maxHeight : 200,
            includeSelectAllOption : true,
            enableCaseInsensitiveFiltering : true,
            disableIfEmpty : true,
            onDropdownHide : function(event) {

            }
        });
        $("#multiselect-button").addClass("width_100 input-sm line-height-5");
        $scope.getCustomerList = function() {
            $scope.tempList = CRRTr.getCustomerList();
            $scope.tempList.then(function(data) {
                console.log(data)
                $scope.customerList = data.employeeList;
                $timeout(function() {
                    $('#employee').multiselect('deselectAll', false);
                    $('#employee').multiselect('updateButtonText');
                    $("#employee").multiselect('rebuild');

                }, 2, false);
            })
        }
        $scope.getCustomerList();
        
        $scope.search=function(){
            $scope.rowCollection = [];
            if($scope.employee != null && $scope.employee != '' && $scope.employee != undefined){
                $scope.quotation.customerCode = $scope.employee.join("','");
            
            
            $scope.tempList = CRRTr.getQuotationList($scope.quotation);
            $scope.tempList.then(function(data) {
                console.log(data)
                $scope.quotationList=data.quotationList;
                $scope.rowCollection = [];
                $scope.rowCollection = $scope.rowCollection.concat($scope.quotationList);
            })
             } else {
	logger.logError("Please select Employee Name!..");
}
        }
        
        $scope.exportData = function(contInvoice) {
            if($scope.employee != null && $scope.employee != '' && $scope.employee != undefined){
                $scope.quotation.customerCode = $scope.employee.join("','");
            
            $http.post('report/auditTrial/quotation/viewExcelCrr',$scope.quotation).success(function(data) {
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
    
    