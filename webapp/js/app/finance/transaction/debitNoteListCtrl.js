'use strict';
app.controller('debitNoteController', function($scope, $rootScope, $http, $location, logger, utilsService, ngDialog, 
        $state,sharedProperties,$window, $controller) {

    $scope.dataLoopCount = 0;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.updatedData = [];
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;

    $scope.debitNoteinvoice = {
            chkvoyage:'',
            vesselid :''
    }
    $scope.debitNoteinvoice.chkvoyage=true;
    
    $scope.emptyObject = {};
    $scope.currentURL=$location.protocol() + '://'+ $location.host() +':'+  $location.port()+"/#" +$location.path();
    if(window.localStorage.getItem('debitnote_list')==$scope.currentURL){
         alert('window ' + $scope.currentURL + ' is already opened');
         setTimeout(window.close(),5000);
        // window.focus();
         //window.open($rootScope.currentURL,'_self').close();
         //$window.location.reload();
         //window.close();
     }else{
         window.localStorage.setItem('debitnote', $scope.currentURL);
         window.localStorage.removeItem('debitnote');
     }
    $scope.getList = function() {
        var url = 'app/debitnote/list?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount + '&formCode='+$('#form_code_id').val();
        $http.get(url).success(function(data) {
            console.log("Grid Data :::::: ");
            console.log(data);
            if (data.success == true && !utilsService.isUndefinedOrNull(data.lDebitNoteBean)) {
                //forloop
                for(var i =0;i<data.lDebitNoteBean.length;i++){
                    var dateSplitted = data.lDebitNoteBean[i].debitNoteDate.split("/").reverse().join("/");
                    var  ms = Date.parse(dateSplitted);
                    console.log(dateSplitted +" : " +ms)
                    data.lDebitNoteBean[i].debitNoteDate1=ms;
              
                 }
                $scope.rowCollection = $scope.rowCollection.concat(data.lDebitNoteBean);
                $scope.payerList = data.payerList;
                sharedProperties.setObject($scope.emptyObject);
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        $scope.offsetCount = $scope.offsetCount + $scope.limitCount;
    };

    $scope.getList();

    $scope.searchDebitNoteDtl = function() {
        $scope.rowCollection = [];
        console.log(" $scope.generalinvoice")
        console.log($scope.generalinvoice)
        
        if($scope.debitNoteinvoice.vesselid != undefined && $scope.debitNoteinvoice.vesselid != ''){
        
        $http.post('app/debitnote/searchDebitNoteDtl', $scope.debitNoteinvoice).success(function(data) {
            if (data.success == true) {
                $scope.rowCollection = [];
                for(var i =0;i<data.lDebitNoteBean.length;i++){
                    var dateSplitted = data.lDebitNoteBean[i].debitNoteDate.split("/").reverse().join("/");
                    var  ms = Date.parse(dateSplitted);
                    console.log(dateSplitted +" : " +ms)
                    data.lDebitNoteBean[i].debitNoteDate1=ms;
              
                 }
                    $scope.rowCollection = $scope.rowCollection.concat(data.lDebitNoteBean);
                    sharedProperties.setObject($scope.emptyObject);
                } else {
                logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        }else{
	logger.logError("Please Select Vessel!..");
}
    }
    
    $scope.formreset = function() {
		$scope.debitNoteinvoice.vesselid = '';
		$scope.debitNoteinvoice.voyageCode = '';
		$scope.debitNoteinvoice.invoiceNo = '';
		$scope.debitNoteinvoice.mloCode = '';
		$scope.debitNoteinvoice.pod = '';
		$scope.debitNoteinvoice.pol = '';
		$scope.debitNoteinvoice.payerCode='';
	}
    
    $http.get('app/commonUtility/getCustomerList').success(function(datas) {
        $scope.customerList = datas;
        }).error(function(datas) {
    });

    $http.get('app/commonUtility/getVesselList').success(function(datas) {
        $scope.vesselList = datas;
        }).error(function(datas) {
    });

    $scope.$watch('debitNoteinvoice.vesselid', function(newValue, oldValue) {
        $scope.debitNoteinvoice.voyageCode = '';
        if ($scope.debitNoteinvoice.vesselid != '') {
            $scope.debitNoteinvoice.vessel = $scope.vesselObj.text;
            $http.get('app/commonUtility/voyageList?vesselCode='+ $scope.debitNoteinvoice.vesselid).success(function(data) {
                $scope.voyageList = data;
            });
        } else {
            $scope.debitNoteinvoice.vessel = '';
        }
    })

    $scope.$watch('debitNoteinvoice.voyageCode', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $http.get('app/PHCInvoice/getPort?voyageCode=' + newValue).success(function(datas) {
                if (datas.length > 0) {
                    $scope.portList = datas;
                }
            }).error(function(data) {
            });
        } else {
            $scope.voyageList = [];
        }
    });
    
    $scope.add = function() {
        $state.go('app.finance.transaction.debitnoteAdd');
    };

    $scope.editRowBtn = function(debitNoteNo){
        $location.url('/transaction/debitnote/add?debitNoteNo='+debitNoteNo);
    };


    $scope.deleteRow = function(debitNoteNo, index) {
        debugger;
        ngDialog.openConfirm().then(function() {
            var myURL = 'app/debitnote/delete';
            $http({
                method : 'post',
                url : myURL,
                data : debitNoteNo,
            }).success(function(data) {
                if (data == true) {
                    var tableData = $scope.rowCollection;
                    $scope.rowCollection.splice(index, 1);
                    logger.logSuccess("deleted successfully");
                    $state.reload();
                } else {
                    logger.logError("Error in deleting Record!");
                }
            }).error(function(data) {
                logger.logSuccess("Error in Delete!");
            });
        });

    };
    
    /**
     * print Debit Note
     */
    $scope.printDebitNoteDiv = function(debitNoteNo){
        
        console.log("for testing print")
        var url = 'app/debitnote/print?debitNoteNo=' + debitNoteNo;
        var wnd = $window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
        wnd.print();   
     }
    $scope.bulkPrint = function(giRowData) {

        var creditNoteCodes = '';
        var len = giRowData.length;
        for (var i = 0; i < len; i++) {
            debugger;
            var rowData = giRowData[i];
            if (typeof rowData.check == "undefined") {
                rowData["check"] = false;
            }
            if (rowData.check == true) {
                if(creditNoteCodes==""){
                    debugger;
                    creditNoteCodes= rowData.debitNoteNo; 
                    console.log("creditNoteCodes1")
                     console.log(creditNoteCodes)
                }
                else{
                    creditNoteCodes +=","+rowData.debitNoteNo;
                    console.log("creditNoteCodes1")
                    console.log(creditNoteCodes)
                }
            }
        }           
      var url = 'app/debitnote/bulkPrint?creditNoteCodes='+creditNoteCodes;
       var wnd = window.open(url, 'Simatech', 'height=400,width=750,top=100,left=100,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
       wnd.print();
    }   
    
    //view functionality
    $scope.view = function(debitNoteNo){
        $location.url('/transaction/debitnote/view?debitNoteNo='+debitNoteNo);
    };
    
    $scope.sendDebitNoteMail = function(debitNoteNo,invoiceNo){
        if(debitNoteNo!=""){
            // ngDialog.close();
            ngDialog.open({
                template : 'debitNoteMail',
                scope : $scope,
                controller : $controller('debitNoteMailCtrl', {
                    $scope : $scope,
                    data : {
                        "debitNoteNo" : debitNoteNo,
                        "invoiceNo" : invoiceNo
                    }
                })
            });
        }
    }

});
/**
 * Mail Controller
 */

app.controller('debitNoteMailCtrl', function($scope, $http, ngDialog, logger, data) {
    console.log(data.debitNoteNo);
    $scope.SendConfirm = function() {
	        var invoiceNo = data.invoiceNo ? data.invoiceNo : '';

        $http.get('app/debitnote/sendMail?debitNoteNo=' + data.debitNoteNo+'&invoiceNo='+invoiceNo ).success(function(data) {
            if (data.success == true) {
                logger.logSuccess("Mail Sent Successfully!");
                ngDialog.close();
            } else {
                logger.logError("Unable to send mail!");
                ngDialog.close();
            }
        }).error(function(data) {
            console.log("data" + data);
        });

    }

    $scope.closeDialog = function() {
        ngDialog.close();
    };
});
