'use strict';
app.controller('coprarRptCtrl', function($scope,$filter, $timeout, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, $window,toaster) {
    $scope.hideUploadIcon=false;
    //$scope.showEmptyLabel = false;
    $scope.offsetCount = 0;
    $scope.limitCount = 100;
    $scope.rowCollectionUpload = [];
    $scope.rowCollectionUploadCSV = [];
    $scope.itemsByPage = 150;
    $scope.vesselList = [];
    $scope.coprarBean = {
            vesselid:'',
            voyageCode:''
    }
    
    $http.get('app/commonUtility/getVesselList').success(function(datas) {
        $scope.vesselList = datas;
        }).error(function(datas) {
    });
    
    $scope.$watch('coprarBean.vesselid', function(newValue, oldValue) {
        $scope.coprarBean.voyageCode = '';
        if ($scope.coprarBean.vesselid != '') {
            $scope.coprarBean.vessel = $scope.vesselObj.text;
            $http.get('app/commonUtility/voyageList?vesselCode='+ $scope.coprarBean.vesselid).success(function(data) {
                $scope.voyageList = data;
            });
        } else {
            $scope.coprarBean.vessel = '';
        }
    })
    $scope.formreset = function() {
    	$scope.coprarBean = {
            vesselid:'',
            voyageCode:''
    	}
    };

    $scope.tab='upload';
    $scope.pushUploadListToRowCollection= function(){
    // alert($scope.danaosToSimaMigrationLpoList.length);
        $scope.tab='upload';
    }
    $scope.pushUploadCSVListToRowCollection= function(){
       // $scope.invoiceList = $scope.danaosToSimaMigrationPinList ;
        $scope.tab='uploadCSV';
    }

    // Get Upload List
    $scope.getUploadList = function() {
        var url = 'coprarReport/list?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount + '&formCode='+$('#form_code_id').val();
        $http.get(url).success(function(data) {
            if (data.success == true && !utilsService.isUndefinedOrNull(data.subSlotList)) {
                $scope.rowCollectionUpload = $scope.rowCollectionUpload.concat(data.subSlotList);
            }
            $scope.showEmptyLabel = $scope.rowCollectionUpload.length == 0 ? true : false;
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        $scope.offsetCount = $scope.limitCount + $scope.offsetCount;
    };

    $scope.getUploadList();

    // Get Upload CSV List
    $scope.getUploadCSVList = function() {
        var url = 'coprarReport/csvlist?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount + '&formCode='+$('#form_code_id').val();
        $http.get(url).success(function(data) {
            if (data.success == true && !utilsService.isUndefinedOrNull(data.subSlotList)) {
                $scope.rowCollectionUploadCSV = $scope.rowCollectionUploadCSV.concat(data.subSlotList);
            }
            $scope.showEmptyLabelCSV = $scope.rowCollectionUploadCSV.length == 0 ? true : false;
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        $scope.offsetCount = $scope.limitCount + $scope.offsetCount;
    };

    $scope.getUploadCSVList();
    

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

  $scope.excelexport=function(voyageNo){
        $scope.searchObject = {
			voyageCode : voyageNo,
            filename : ''
        };
       var d = new Date();
       var n = d.getMinutes();
       var s = d.getSeconds();
       var mon=Number(d.getMonth())+1;
       var day=d.getDate();
       var yr=d.getFullYear();
       var ms=d.getMilliseconds();
       $scope.filePath = "filePath/" + "COPRAR_Report_"+voyageNo+".xlsx";
       $scope.filename="COPRAR_Report_"+voyageNo+".xlsx";
       $scope.searchObject.filename = "COPRAR_Report_"+voyageNo;
       $http.post('coprarReport/excelexport', $scope.searchObject).success(function(data) {
                $timeout(function() {
                    $('#excelExport').simulateClick('click')
                }, 100);
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }   


  $scope.excelexportCSV=function(voyageNo){
        $scope.searchObject = {
			voyageCode : voyageNo,
            filename : ''
        };
       var d = new Date();
       var n = d.getMinutes();
       var s = d.getSeconds();
       var mon=Number(d.getMonth())+1;
       var day=d.getDate();
       var yr=d.getFullYear();
       var ms=d.getMilliseconds();
       $scope.filePathCSV = "filePath/" + "COPRAR_CSV_Report_"+voyageNo+".xlsx";
       $scope.filenameCSV="COPRAR_CSV_Report_"+voyageNo+".xlsx";
       $scope.searchObject.filename = "COPRAR_CSV_Report_"+voyageNo;
       $http.post('coprarReport/excelexportCSV', $scope.searchObject).success(function(data) {
                $timeout(function() {
                    $('#excelExportCSV').simulateClick('click')
                }, 100);
       		/*$('#exportCSV').remove();
        	$('.excel').append('<div id="exportCSV"></div>');
        	var file='<a id="exportCSV" stype="display:none" href="filePath/'+$scope.filename+'" download="'+$scope.filename+'"></a>'
            $('#exportCSV').append(file);
            $("#exportCSV").bind('click', function() {
            });
            $('#exportCSV').simulateClick('click');*/
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    } 

    // navigate to add page
    $scope.add = function() {
        $location.path('booking/bookingrequest/add');
    };

    // navigate to edit page
    $scope.editbookingRequest = function(bookingReqId) {
        $location.path('booking/bookingrequest/edit/' + bookingReqId);

    };

    // navigate to view page
    $scope.viewBookingRequest = function(bookingReqId) {
        $location.path('booking/bookingrequest/view/' + bookingReqId);

    }

    // excel

    // $scope.hideAddIcon=true;
    // $scope.hideEditIcon=true;

    $scope.fileUpload = function() {
        ngDialog.close();
        ngDialog.open({
            template : 'fileModal',
            scope : $scope
        });
    };

    $rootScope.uploadFile = function(element) {

        console.log("excel file");
        $scope.excelfile = element.files[0];
        console.log($scope.excelfile);
    }

    $rootScope.closeFileDialog = function() {
        ngDialog.close();
    };

    $rootScope.uploadBookingRequest = function(actionFlag) {
        if($scope.excelfile != undefined && $scope.excelfile.size > 0){
            ngDialog.close();
        var excelfile = $scope.excelfile;
        var fileExtension = excelfile.name;
        var fName = [];
        fName = fileExtension.split(".");
       // for (var i = 0; i < fName.length; i++) {
            if (fName[fName.length - 1] == "XLS" || fName[fName.length - 1] == "xls") {
                var frmData = new FormData();
                frmData.append("file", excelfile);
                frmData.append("actionFlag",actionFlag);
                $.ajax({
                    type : "POST",
                    url : "coprarReport/uploadfile",
                    data : frmData,
                    contentType : false,
                    processData : false,
                    success : function(result) {
                        console.log("result")
                        console.log(result)
                        if (result.success) {
                            if(result.message!=undefined && result.message!='' && result.message.includes('credit customer')){
                                toaster.pop('error', "Please check errors" ,result.message, 50000, 'trustedHtml');
                                ngDialog.openConfirm({
                                    template :

                                    ' <div class="modal-header">ERROR</div> ' + '  <div class="row"> ' + '  <div class="col-lg-12"> ' + '   <div class="col-lg-12"> ' +result.message+ '  <div class="modal-footer">' +

                                    '    <button class="btn btn-danger" ng-click="closeThisDialog()">Close</button>' + '  </div>',                  
                                    plain : true,
                                    scope : $scope
                                })
                            }else{
                                $scope.errorData =  result.message;
                                logger.logSuccess("File Uploaded Successfully");
                                    ngDialog.open({
                                        template : 'uploadAlertModal',
                                        scope : $scope,
                                        showClose: false
                                    });        
                                }
                            
                        } else {
//                            logger.logError(result.message);
                            toaster.pop('error', "Please check errors" ,result.message, 50000, 'trustedHtml');
                            $scope.uploadFailAlertModalMsg =result.message; 
                            ngDialog.open({
                                template : 'uploadFailAlertModal',
                                scope : $scope,
                                showClose: false
                            });
                        }

                    }

                });
            } else {
          logger.logError('Please upload file in .xls format')
}

       // }
      }else{
          logger.logError('Please choose a file !')
      }
    }

    $rootScope.uploadCSV = function(actionFlag,bean) {
        if($scope.excelfile != undefined && $scope.excelfile.size > 0){
			if (bean.vesselid != null && bean.vesselid != '' && bean.vesselid != undefined && bean.voyageCode != null && bean.voyageCode != ''  && bean.voyageCode != undefined) {
            ngDialog.close();
        var excelfile = $scope.excelfile;
        var fileExtension = excelfile.name;
        var fName = [];
        fName = fileExtension.split(".");
       // for (var i = 0; i < fName.length; i++) {
            if (fName[fName.length - 1] == "csv" || fName[fName.length - 1] == "csv") {
                var frmData = new FormData();
                frmData.append("file", excelfile);
                frmData.append("actionFlag",actionFlag);
                frmData.append("vessel",$scope.coprarBean.vesselid);
                frmData.append("voyage",$scope.coprarBean.voyageCode);
                $.ajax({
                    type : "POST",
                    url : "coprarReport/uploadCSVfile",
                    data : frmData,
                    contentType : false,
                    processData : false,
                    success : function(result) {
                        console.log("result")
                        console.log(result)
                        if (result.success) {
                            if(result.message!=undefined && result.message!='' && result.message.includes('credit customer')){
                                toaster.pop('error', "Please check errors" ,result.message, 50000, 'trustedHtml');
                                ngDialog.openConfirm({
                                    template :

                                    ' <div class="modal-header">ERROR</div> ' + '  <div class="row"> ' + '  <div class="col-lg-12"> ' + '   <div class="col-lg-12"> ' +result.message+ '  <div class="modal-footer">' +

                                    '    <button class="btn btn-danger" ng-click="closeThisDialog()">Close</button>' + '  </div>',                  
                                    plain : true,
                                    scope : $scope
                                })
                            }else{
                                $scope.errorData =  result.message;
                                logger.logSuccess("File Uploaded Successfully");
                                    ngDialog.open({
                                        template : 'uploadAlertModal',
                                        scope : $scope,
                                        showClose: false
                                    });        
                                }
                            
                        } else {
//                            logger.logError(result.message);
                            toaster.pop('error', "Please check errors" ,result.message, 50000, 'trustedHtml');
                            $scope.uploadFailAlertModalMsg =result.message; 
                            ngDialog.open({
                                template : 'uploadFailAlertModal',
                                scope : $scope,
                                showClose: false
                            });
                        }

                    }

                });
            } else {
          		logger.logError('Please upload file in .csv format')
			}
			} else {
         		logger.logError('Please select vessel & voyage for upload!')
			}
      }else{
          logger.logError('Please choose a file !')
      }
    }
          
    
    $scope.closeErrorDialog = function() {
        ngDialog.close();
    }
    
$scope.deleteAllBooking =function(){
        $location.path('booking/bookingrequest/delete');
    }

});
