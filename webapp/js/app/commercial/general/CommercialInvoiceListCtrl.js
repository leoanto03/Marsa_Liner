'use strict';
app.controller('CommercialInvoiceListCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, sharedProperties, $state, $stateParams, validationService, toaster,$filter) {

    /*$scope.finYearList = [ {"id" : "2024","id" : "2023","id" : "2022","id" : "2021","id" : "2020","id" : "2019","id" : "2018","text" : "2017"},{"id" : "2016","text" : "2016"},{"id" : "2015","text" : "2015"},{"id" : "2014","text" : "2014"},
                     {"id" : "2013","text" : "2013"},{"id" : "2012","text" : "2012"},{"id" : "2011","text" : "2011"},
                     {"id" : "2010","text" : "2010"}];*/

	$scope.form_code_id = 'F0358';
	$scope.finYearList=[];
    var d = new Date();
    var n = d.getFullYear();
    for(var i=2015;i<=n+3;i++){
        var year={"id" : i.toString(),"text" : i.toString()};
        $scope.finYearList.push(year);
    }

    $scope.rowCollectionCommercialInv=[]; 
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    
    $scope.commercialInvoice = {
            ciNo:'',invoiceNo:'',vessel:'',company:'',amount:'',dateReceived:'', details:'',section:'',
            remarks:'', finYear: ''
    };
    $scope.commercialTestInvoice = {
            ciNo:'',invoiceNo:'',vessel:'',company:'',amount:'',dateReceived:'', details:'',section:'',
            remarks:'', finYear: ''
    };
    
    
    
	$scope.isUpdate = false;
	angular.forEach($scope.finYearList, function(key, index) {
		$scope.currentYear = new Date().getFullYear();
		if (key.id == $scope.currentYear) {
			$scope.commercialInvoice.finYear = key.id;
		}
	})
    
    $scope.getList = function(finYear) {
        $scope.rowCollectionCommercialInv=[]; 
        $scope.rowCollection = [];
        var url = 'app/CommercialInvoice/list?finYear='+finYear;
        $http.get(url).success(function(data) {
            if (data.success == true) {
                
                $scope.rowCollectionCommercialInv = $scope.rowCollectionCommercialInv.concat(data.insClaimList);
                $scope.rowCollection = $scope.rowCollection.concat(data.insClaimList);
                
                
            //forloop...time to ms
                  for(var i =0;i<data.insClaimList.length;i++){
                      var dateSplitted = data.insClaimList[i].dateReceived.split("/").reverse().join("/");
                      var  ms = Date.parse(dateSplitted);
                      console.log(dateSplitted +" : " +ms)
                      data.insClaimList[i].dateReceived1=ms;
                  }
                  
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    };

    $scope.getList($scope.commercialInvoice.finYear);
    $scope.editRow = function(commercialInvoiceNo) {
        if (!utilsService.isUndefinedOrNull(commercialInvoiceNo)) {
            $scope.commercialInvoice=angular.copy($scope.commercialTestInvoice);
            $scope.isUpdate = true;
            var obj=$filter('filter')($scope.rowCollectionCommercialInv,{
                ciNo : commercialInvoiceNo
            },true)[0];
            $scope.commercialInvoice=angular.copy(obj); 
        }
    };
    
    $scope.deleteRow = function(commercialInvoiceNo, index) {
        ngDialog.openConfirm().then(function() {
            var myURL = 'app/CommercialInvoice/delete/' + commercialInvoiceNo;
            $http.get(myURL).success(function(data) {
                if (data.success) {
                    $scope.displayedCollection.splice(findObjectIndex(commercialInvoiceNo, $scope.displayedCollection, 'commercialInvoiceNo'), 1);
                    logger.logSuccess("Record deleted successfully");
                } else {
                    logger.logError("You Can't Delete this Record, Related Data Exist");
                }
            }).error(function(data) {
                logger.logError("Error Occurred");
            });
        });
    };
    
    
    /** 
     Save and Update Functionality **************************
     */
    $scope.save = function(commercialInvoiceForm, commercialInvoice) {	
        if (new validationService().checkFormValidity(commercialInvoiceForm)) {
            $http.post('app/CommercialInvoice/insert', $scope.commercialInvoice).success(function(result) {
                if (result.success) {
                    logger.logSuccess("Saved successfully");
                    $scope.getList($scope.commercialInvoice.finYear);
                    $scope.cancel();
                } else {
                    logger.logError("Error.Unable to save");
                }
            }).error(function(result) {
                logger.logError("Error.Unable to save");
            })
        } else {
            toaster.pop('error', "Please correct the errors", logger.getErrorHtmlNew($scope.commercialInvoiceForm.$validationSummary), 555000, 'trustedHtml');
            return false;
        }
    };

    $scope.update = function(commercialInvoiceForm, commercialInvoice) {
        if (new validationService().checkFormValidity($scope.commercialInvoiceForm)) {
            $http.post('app/CommercialInvoice/update', $scope.commercialInvoice).success(function(result) {
                if (result.success) {
                    logger.logSuccess("Updated successfully");
                    $scope.getList($scope.commercialInvoice.finYear);
                    $scope.cancel();
                } else {
                    logger.logError("Error.Unable to Update");
                }
            }).error(function(result) {
                logger.logError("Error.Unable to Update");
            })
        } else {
            toaster.pop('error', "Please correct the errors", logger.getErrorHtmlNew($scope.commercialInvoiceForm.$validationSummary), 555000, 'trustedHtml');
            return false;
        }
    };
    
    
    $scope.cancel= function(){
      new validationService().resetForm($scope.commercialInvoiceForm);
      $scope.commercialInvoice=angular.copy($scope.commercialTestInvoice);
      $scope.isUpdate = false;
    };

    $scope.getCommercialInvList=function(finYear){
        $scope.getList(finYear);
    }

    $scope.exportCommercialReport = function(finYear) {
    var url = 'app/CommercialInvoice/exportExcel?finYear=' + $scope.commercialInvoice.finYear;
    $http.post(url).success(function(result) {
        if (result.success) {
            $('#exportXl').append('<a id="civExcelExport" stype="display:none" href="filePath/' + result.code + '.xlsx" download="' + $scope.commercialInvoice.finYear + '_Commercial_Invoice_Report.xlsx"></a>');
            $("#civExcelExport").bind('click', function() {
            });
            $('#civExcelExport').simulateClick('click');
        } else {

        }

    }).error(function(result) {

    });
   };
   $.fn.simulateClick = function() {
       return this.each(function() {
           if ('createEvent' in document) {
               var doc = this.ownerDocument, evt = doc.createEvent('MouseEvents');
               evt.initMouseEvent('click', true, true, doc.defaultView, 1, 0, 0, 0, 0, false, false, false, false, 0, null);
               this.dispatchEvent(evt);
           } else {
               this.click(); 
           }
       });
   };

});
