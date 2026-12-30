
app.controller('presentationCtrl', function($scope, $rootScope, $http, $location, logger, utilsService, ngDialog, $state,sharedProperties,$window) {

    $scope.dataLoopCount = 0;
    $scope.from = 0;
    $scope.to = 100;
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    
    $scope.getJVSwapAccListUtil = function(limit, offset) {
        var start = new Date().getTime();
        console.log("::$scope.limitCount:::::::::::" + $scope.limitCount);
        var url = 'app/chqPresentation/list?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount + '&formCode='+$('#form_code_id').val();
        $http.get(url).success(function(data) {
            if (data.success == true) {
                $scope.pushJVSwapListUtil(data);
                $scope.dataLoopCount++;
            } else {
                if ($scope.dataLoopCount == 0) {
                    $scope.showEmptyLabel = true;
                }
                logger.logError("Error Please Try Again");
            }
            var end = new Date().getTime();
            var time = end - start;
            console.log('Execution time: ' + time);
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });

    };
    $scope.pushJVSwapListUtil = function(data) {
        if (utilsService.isUndefinedOrNull(data.swapMasterList)) {

            $scope.showEmptyLabel = true;

        } else {

            $scope.rowCollection = $scope.rowCollection.concat(data.swapMasterList);

        }
    };
    $scope.getJVSwapAccListUtil();


   $scope.add = function() {
   $state.go('app.finance.transaction.presentation.add'); };

    $scope.editpr = function(prCode){
           $location.url('/transaction/presentation/add?prCode='+prCode);

   };
   
   $scope.view = function(prCode) {  
       $location.url('/transaction/presentation/view/'+prCode);
   }
   
   $scope.cancel = function() {
       $location.path("/transaction/presentation/list");
   };


   $scope.exportExcel=function(){
       $http.post("app/chqPresentation/excelExport").success(function(response) {
           
           $('#exportXl').remove();
           $('.excel').append('<div id="exportXl"></div>');
                   var file='<a id="tbExcelExport" stype="display:none"  href="filePath/Cheque_Presentation.xls" download="Cheque_Presentation.xls"></a>'
               
                  $('#exportXl').append(file);
                  $("#tbExcelExport").bind('click', function() {
                  });
                  $('#tbExcelExport').simulateClick('click');
                  logger.logSuccess("Exported successfully!");
            }).error(function(result) {
            logger.logError("Error Please Try Again");
        });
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
               





     $scope.deleteRow = function(prCode, index) {
       debugger;
       ngDialog.openConfirm().then(function() {
           var myURL = 'app/chqPresentation/delete';
           $http({
               method : 'post',
               url : myURL,
               data : prCode,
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

});

app.controller('presentationAddCtrl', function($scope, $window, $rootScope, $location, $http, logger, $log, $filter, ngDialog, $modal,$state, utilsService,$timeout) {

    $scope.presentation = {
            prCode : '',
            customerCode : '',
            customerName : '',
            chqNo : '',
            chqDate : '',
            chqAmnt : '',
            exgrate : '',
            presentDate : '',
            status : '',
            realisedDate : '',
            companyCode : '',
            companyName : '',
            drwnBank : '',
            depositBank : '',
            chqRcvdDate : '',
            files : [],
            usd:''
            
        };

    $scope.view = true;
    $scope.payerList = [];
    $scope.companyList = [];
    $scope.isEdit = false;
    
    $rootScope.uploadFile = function(element) {
        $scope.excelfile = element.files[0];
    }
    $scope.files = [];
    $scope.adduploadfiles = function() {
        var obj = []

        if ($scope.checkundefined($scope.excelfile)) {
            logger.logError("Please select the file");
        } else {
            obj = $filter('filter')($scope.presentation.files, {
                filename : $scope.excelfile.name
            }, true);
        }

		if (obj != undefined && obj.length > 0) {
			logger.logError($scope.excelfile.name + " same file already added");
		} else {
			var frmData = new FormData();
			frmData.append("file", $scope.excelfile);
			$.ajax({
				type: "POST",
				url: "app/commonUtility/validateFile",
				data: frmData,
				contentType: false,
				processData: false,
				success: function(result) {
					if (!result.success) {
						logger.logError(result.message);
					} else {
						$timeout(function() {
							$scope.files.push($scope.excelfile);
							$scope.presentation.files.push({
								filename: $scope.excelfile.name,
								filepath: '',
								invoiceno: ''
							});
						}, 1000);
					}
				}
			});

		}

		console.log("Test");
		console.log($scope.presentation.files);

    }
    
    
    
    $scope.deleteuploadfiles = function(filename) {
        $scope.tempfiles = [];
        $scope.tempfilename = [];
        angular.forEach($scope.files, function(row, index) {
            if (filename != row.name) {
                $scope.tempfiles.push(row);
            }

        });

        angular.forEach($scope.presentation.files, function(row, index) {
            if (filename != row.filename) {
                $scope.tempfilename.push(row);
            }

        });
        $scope.files = $scope.tempfiles;
        $scope.presentation.files = $scope.tempfilename;

    }
    
    $scope.checkundefined = function(value) {
        var invalid = false;
        if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
            invalid = true;
        }
        return invalid;

    }    
    

    $http.get('app/commonUtility/getSubAccountCodeListTradeDebtorsCR').success(function(datas) {
        debugger;
        $scope.payerList = datas;
        }).error(function(datas) {
            $scope.payerList = [];
    });

    $http.get('app/usermaster/getCompanyList?formCode='+$('#form_code_id').val()).success(function(datas) {
        $scope.companyList = datas;
        var foundItemDest = $filter('filter')($scope.companyList, { baseCompany:  1 })[0];
        $scope.creditnoteAcctData.companyCode=foundItemDest.id;
    }).error(function(datas) {
        $scope.companyList = [];
    });

    $('#chqDate').datetimepicker({
        format : 'DD/MM/YYYY'
    });

    $('#presentDate').datetimepicker({
        format : 'DD/MM/YYYY'
    });

    $('#chqRcvdDate').datetimepicker({
        format : 'DD/MM/YYYY'
    });

    var today = new Date();
    var dd = today.getDate();
    var mm = today.getMonth() + 1;

    var yyyy = today.getFullYear();
    if (dd < 10) {
        dd = '0' + dd;
    }
    if (mm < 10) {
        mm = '0' + mm;
    }
    var today = dd + '/' + mm + '/' + yyyy;
    $scope.presentation.chqDate = today;
    $scope.presentation.presentDate = today;
    $scope.presentation.chqRcvdDate = today;
    $scope.checkDatesCL = function(presentDate){
        var res =  $scope.presentation.presentDate.split("/");
        $http.get('app/cashbankreceipt/getloggedcompany?closingDate='+ $scope.presentation.presentDate).success(function(datas) {
            if(datas){
                logger.logError("Account closed for year "+ res[2]);
                $scope.presentation.presentDate = today;
            }
        })
    }


    $scope.onSubmit = function() {
        debugger;
        $scope.presentation.chqDate =$('#txtchqDate').val();
        //$scope.presentation.presentDate =$('#txtpresentDate').val();
        $scope.presentation.chqRcvdDate =$('#txtchqRcvdDate').val();

        if($scope.presentation.customerCode != ""){
            if($scope.presentation.companyCode != ""){
                if($scope.presentation.chqNo != ""){
                    if($scope.presentation.chqAmnt > 0){
                        $scope.save();
                    } else
                        logger.logError("Please Enter Cheque Amount");
                } else
                    logger.logError("Please Enter Cheque No");
            } else
                logger.logError("Please Select Company");
        }
        else
            logger.logError("Please Select Customer");
    };

    $scope.save = function() {
        debugger;

        if($scope.isEdit==false){

            $http.post('app/chqPresentation/save',  $scope.presentation).success(function(result) {
                if (result.success == true) {
                    
                    result.code = result.sReceiptCode;
                    if ($scope.files.length > 0) {
                        angular.forEach($scope.files, function(files, index) {
                            var frmData = new FormData();
                            frmData.append("file", files);
                            frmData.append("quotation", result.code);
                            $.ajax({
                                type : "POST",
                                url : "app/Quotation/saveuploadfile",
                                data : frmData,
                                contentType : false,
                                processData : false,
                                success : function(result) {
                                    logger.logSuccess("Created successfully!");
                                    $location.path("/transaction/presentation/list");
                                }
                            });
                        });

                    }
                    
                    logger.logSuccess("Created successfully!");
                    $location.path("/transaction/presentation/list");
                }else{
                    logger.logError("Unable to Save");
                }
            }).error(function(result) {
                console.log("data" + result);
            });
        }
        else{
            $http.post('app/chqPresentation/update', $scope.presentation).success(function(result) {
                console.log("::::::::::::  result    :::::::::::   "+result);
                if (result) {
                    
                    result.code = result.sReceiptCode;
                    if ($scope.files.length > 0) {
                        angular.forEach($scope.files, function(files, index) {
                            var frmData = new FormData();
                            frmData.append("file", files);
                            frmData.append("quotation", result.code);
                            $.ajax({
                                type : "POST",
                                url : "app/Quotation/saveuploadfile",
                                data : frmData,
                                contentType : false,
                                processData : false,
                                success : function(result) {
                                    logger.logSuccess("Created successfully!");
                                    $location.path("/transaction/presentation/list");
                                }
                            });
                        });

                    }
                    
                    logger.logSuccess("Updated successfully!");
                    $location.path("/transaction/presentation/list");
                } else {
                    logger.logError("Not Updated!");
                }
            }).error(function(data) {
                console.log("data" + data);
            });

        }
    };

    $scope.cancel = function() {
        $location.path("/transaction/presentation/list");
    };



    /*
    *
    * Edit Functionality
    * */

   var prCode = $location.search().prCode;

   console.log('prCode :::::::::::::::::');
   console.log(prCode);

   if (prCode != undefined) {
       var formData=new FormData();
       formData.append("prCode", prCode);
       $scope.isEdit = true;
      $http.get('app/chqPresentation/getDataforEdit?prCode=' + prCode).success(function(data) {
           debugger;

           console.log('Edit Data:::::::::::::::::');
           console.log(data);
           console.log(data.customerCode);

           /*$scope.customerList = data.customerList;
           $scope.companyList = data.comapnyList;*/
           $scope.presentation = data;

       }).error(function(data) {
           logger.logError("Unable to Get Data");
       });

   } else {
       $scope.isEdit = false;
   }


   $scope.validateAmount = function(e) {
       if (e.which != 8 && e.which != 0 && (e.which < 48 || e.which > 57)) {
           //display error message
           $("#errmsg").html("Digits Only").show().fadeOut("slow");
                  return false;
       }
   };

});

app.controller('presentationCtrlview', function($scope, $window, $rootScope, $location, $http, logger, $log, ngDialog, $modal,$state,$stateParams, utilsService,$timeout) {
    
    debugger;
    var prCode=$stateParams.prCode;

    console.log('prCode :::::::::::::::::');
    console.log(prCode);

    if (prCode != undefined) {
        var formData=new FormData();
        formData.append("prCode", prCode);
        $scope.isEdit = true;
       $http.get('app/chqPresentation/getDataforEdit?prCode=' + prCode).success(function(data) {
            debugger;

            console.log('Edit Data:::::::::::::::::');
            console.log(data);
            console.log(data.customerCode);

            /*$scope.customerList = data.customerList;
            $scope.companyList = data.comapnyList;*/
            $scope.presentation = data;

        }).error(function(data) {
            logger.logError("Unable to Get Data");
        });

    } else {
        $scope.isEdit = false;
    }
    
    $scope.cancel = function() {
        $location.path("/transaction/presentation/list");
    };
    
    $scope.downloadNewFile = function(id) {
        $("#tbnewExport" + id).bind('click', function() {
            // alert('clicked');

        });
        $("#tbnewExport" + id).simulateClick('click');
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

