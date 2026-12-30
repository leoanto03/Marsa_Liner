'use strict';
app.factory('SCHEDULEVOYAGE', function($http, $q, logger) {
    var SCHEDULEVOYAGE = new Object();
    SCHEDULEVOYAGE.getScheduleVoyageList = function(obj) {
        var voyageData = $q.defer();
        var List;
        var formCode = $('#form_code_id').val();
        $http.post('voyage/scheduleVoyage/getScheduleVoyageList', formCode).success(function(scheduleVoyageResultBean) {
            if (scheduleVoyageResultBean.success == true) {
                voyageData.resolve(scheduleVoyageResultBean);
            } else {
                logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        return voyageData.promise;
    }
    return SCHEDULEVOYAGE;

})
app.controller('imrscheduleVoyageListCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService, SCHEDULEVOYAGE, $state,$timeout, sharedProperties) {
    $scope.voyageList = [];
    $scope.reasonList = [ {
        id : 'Dry Dock',
        text : 'Dry Dock'
    }, {
        id : 'OFF Hire',
        text : 'OFF Hire'
    }, {
        id : 'Repair',
        text : 'Repair'
    }, {
        id : 'Voyage Cut',
        text : 'Voyage Cut'
    }, {
        id : 'Bunker Supply',
        text : 'Bunker Supply'
    } ]
    $scope.scheduleVoyageList = [];
    $scope.searchPlanVoyageList = [];
    $scope.portList = [];
    $scope.rowCollection = [];
    $scope.scheduleVoyage = {
        vesselScheduleId:'',
        vesselVoyageScheduleId:'',
        vesselCode:'',
        vesselType:'',
        vesselName:'',
        serviceCode:'',
        voyageId : '',
        voyageStatus:''
    };
    $scope.getScheduleVoyageList = function() {
//        debugger;
        $scope.tempList = SCHEDULEVOYAGE.getScheduleVoyageList($scope.scheduleVoyage.voyageId);
        $scope.tempList.then(function(data) {
            console.log(data)
            $scope.scheduleVoyageList = data.scheduleVoyageMainList;
            $scope.rowCollection = [];
            $scope.rowCollection = $scope.rowCollection.concat($scope.scheduleVoyageList);
        })
    }
    $scope.getScheduleVoyageList();

    $scope.add = function() {
        $location.url('operations/voyage/scheduleVoyage/add');

    }
    $scope.editVoyage = function(objVoyage) {
        console.log(objVoyage);
        $location.url('operations/voyage/scheduleVoyage/add?vesselCode=' + objVoyage.vesselCode + '&serviceCode=' + objVoyage.serviceCode+'&vesselName='+objVoyage.vesselName+'&flag=E');
    }
    
    $scope.viewVoyage = function(objVoyage) {
        console.log(objVoyage);
        $location.url('operations/voyage/scheduleVoyage/add?vesselCode=' + objVoyage.vesselCode + '&serviceCode=' + objVoyage.serviceCode+'&vesselName='+objVoyage.vesselName+'&flag=V');
    }
    $scope.deleteWholeVoyage = function(scheduleVoyage, index) {
        
         ngDialog.openConfirm().then(function() {
            var myURL = 'voyage/scheduleVoyage/checkglvoyage';
                $http({
                    method : 'post',
                    url : myURL,
                    data : scheduleVoyage,
                }).success(function(data) {
                    if (data == true) {
                        
                       var myURL = 'voyage/scheduleVoyage/deleteWholeVoyage';
                $http({
                    method : 'post',
                    url : myURL,
                    data : scheduleVoyage,
                }).success(function(data) {
                    if (data == true) {
                        $scope.rowCollection.splice(index, 1);
                        logger.logSuccess("Voyage Deleted Successfully");
                    } else {
                        logger.logError("Error in Delete Voyage!");
                    }
                }).error(function(data) {
                    logger.logSuccess("Error in Delete Voyagee!");
                }); 
                        
                    } else {
                        logger.logError("Unable to delete!. System transaction's existing for the voyage in system.!");
                    }
                }).error(function(data) {
                    logger.logSuccess("Error in Delete Voyagee!");
                });
        }, function(reason) {
            console.log('Modal promise rejected. Reason: ', reason);
        });
        
        
        
        
    };

    $scope.searchPlanVoyage = function() {
        $scope.getScheduleVoyageList();
    }
//Excel Upload
    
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
        
        console.log("upload file");
        if($scope.excelfile != undefined && $scope.excelfile.size > 0){
            ngDialog.close();
        var excelfile = $scope.excelfile;
        var fileExtension = excelfile.name;
        var fName = [];
        fName = fileExtension.split(".");
        for (var i = 0; i < fName.length; i++) {
            if (fName[i] == "xls" || fName[i] == "xlsx") {
                var frmData = new FormData();
                frmData.append("file", excelfile);
                frmData.append("actionFlag",actionFlag);
                $.ajax({
                    type : "POST",
                    url : "voyage/scheduleVoyage/uploadFile",
                    data : frmData,
                    contentType : false,
                    processData : false,
                    success : function(result) {
                        console.log("result")
                        console.log(result)
                        if (result.success) {
                            logger.logSuccess("File Uploaded Successfully");
                        } else {
                            logger.logError(result.message);
                        }

                    }

                });
            }

        }
      }else{
          logger.logError('Please choose a file !')
      }
    }
    
    
    $scope.sendTRNEDI = function(voyageNo){
        $("#ediTRNExport"+voyageNo).attr('href',"");
        $http.get('voyage/scheduleVoyage/vesselScheduleTRNSMREDI?voyageNo='+voyageNo).success(function(resultbean) {
            if (resultbean.success == true) {
              $("#ediTRNExport"+voyageNo).attr('href',"hmmedi/"+resultbean.fileName)
                $("#ediTRNExport"+voyageNo).bind('click', function() {
                });
                $('#ediTRNExport'+voyageNo).simulateClick('click');
            } else {
                logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
            //logger.logError("Error Please Try Again");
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
    
    
    $scope.syncVoyage = function(voyageId, index) {
		var url = 'app/gfsIntegration/syncScheduleVoyage?voyageId=' + voyageId;
		$http.get(url).success(function(result) {
			if (result.success == true) {
				logger.logSuccess(result.message);
			} else {
				logger.logError(result.message);
			}
		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});

	};
	
	$scope.vesselUtil = {
		    vesselId: '',
		    vesselli: [],
		    serviceId: '',
		    sectorId: '' 
		};

	
	 $scope.searchDtl = function(vesselUtil) {
	        console.log(vesselUtil);
	        
	        $scope.searchObject = {
	        		vesselCode:'',
	        		serviceCode: '',
	        		formCode:''
	        }
	        
	        if (vesselUtil.vesselId != '' && vesselUtil.vesselId != null)
	            $scope.searchObject.vesselCode = vesselUtil.vesselId;

	        if (vesselUtil.sectorId != '' && vesselUtil.sectorId != null)
	            $scope.searchObject.serviceCode = vesselUtil.sectorId;
	        
	        var formCode = $('#form_code_id').val();
	        
	        $scope.searchObject.formCode = formCode;
	        
	        $http.post('voyage/scheduleVoyage/getScheduleVoyageSearch', $scope.searchObject).success(function(data) {
	            if (data.success == true) {
	            	$scope.rowCollection = data.scheduleVoyageMainList;
	            } else {

	                $scope.showEmptyLabel = true;

	                logger.logError("Error Please Try Again");
	            }
	        }).error(function(data) {
	            logger.logError("Error Please Try Again");
	        });
		
	}
	
	$scope.vesselList = [];
	
//	$scope.getVesselList = function () {
//
//	    var formCode = $('#form_code_id').val();
//
//	    $http.get('voyage/scheduleVoyage/getVesselList?formCode=' + formCode)
//	        .success(function (datas) {
//
//	            $scope.vesselList = datas.vesselList;
//
////	            // Default select first vessel
////	            if ($scope.vesselUtil.vesselli.length === 0 && $scope.vesselList.length > 0) {
////	                $scope.vesselUtil.vesselli = [$scope.vesselList[0]];
////	                $scope.vesselUtil.vesselId = "'" + $scope.vesselList[0].id + "'";
////	                $scope.loadServiceList();  // Load services automatically
////	            }
//
//	            // Apply MultiSelect
//	            $timeout(function () {
//	                $("#ves_id").multiselect('destroy').multiselect({
//	                    maxHeight: 200,
//	                    includeSelectAllOption: true,
//	                    selectAllText: 'Select All',
//	                    enableFiltering: true,
//	                    enableCaseInsensitiveFiltering: true,
//	                    filterPlaceholder: 'Search',
//	                    onChange: function (element, checked) {
//
//	                        var ct = "";
//	                        angular.forEach($scope.vesselUtil.vesselli, function (item) {
//	                            ct += ct === "" ? "'" + item.id + "'" : ",'" + item.id + "'";
//	                        });
//
//	                        $scope.vesselUtil.vesselId = ct;
//	                       
//	                    }
//	                });
//	            }, 10);
//
//	        })
//	        .error(function () {
//	            logger.logError("Error loading vessels");
//	        });
//	};
	
	$scope.$watchCollection('vesselUtil.sectorId', function (newVal, oldVal) {


	    var formCode = $('#form_code_id').val(); 


	    $http.get('voyage/scheduleVoyage/getVessel', {
	        params: {
	            formCode: formCode,
	            sectorId: newVal
	        }
	    }).success(function (datas) {

	        $scope.vesselList = datas.vesselList;

	        $timeout(function () {
	            $("#ves_id").multiselect('destroy').multiselect({
	                maxHeight: 200,
	                includeSelectAllOption: true,
	                selectAllText: 'Select All',
	                enableFiltering: true,
	                enableCaseInsensitiveFiltering: true,
	                filterPlaceholder: 'Search',
	                onChange: function () {

	                    var ct = "";
	                    angular.forEach($scope.vesselUtil.vesselli, function (item) {
	                        ct += ct === "" ? "'" + item.id + "'" : ",'" + item.id + "'";

	                    });

	                    $scope.vesselUtil.vesselId = ct;
	                }
	            });
	        }, 10);
	        
	        console.log($scope.vesselUtil.vesselId);

	    }).error(function () {
	        logger.logError("Error loading vessels");
	    });

	});


//	$scope.getVesselList();
	
	$scope.getList = function() {
		if(($scope.vesselUtil.vesselId != undefined && $scope.vesselUtil.vesselId != '')&& ($scope.vesselUtil.serviceId != undefined && $scope.vesselUtil.serviceId != '')){
        $http.get('voyage/scheduleVoyage/viewReport?vesselId=' + $scope.vesselUtil.vesselId + '&serviceId=' 
        	    + $scope.vesselUtil.serviceId).success(function(data) {
            if (data) {
	       // $scope.rowCollection = data.beanList;
            	$scope.scheduleVoyageList = data.scheduleVoyageMainList;
                $scope.rowCollection = [];
                $scope.rowCollection = $scope.rowCollection.concat($scope.scheduleVoyageList);
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        }else{
			logger.logError("Please select the vessel and Service!");
		}
    };
    
   
    
    $scope.loadServiceList = function () {

        var url = 'voyage/scheduleVoyage/getService';

        $http.get(url).success(function (datas) {

            $scope.serviceList = datas[0] || [];

            // Reset selection
            $scope.vesselUtil.sectorId = '';
            $scope.vesselUtil.serviceId = '';

            // Auto select first service (optional)
//            if ($scope.serviceList.length > 0) {
//                $scope.vesselUtil.sectorId = $scope.serviceList[0].id;
//                $scope.vesselUtil.serviceId = "'" + $scope.serviceList[0].id + "'";
//            }

        }).error(function () {
            logger.logError("Error loading services");
        });
    };
    
	$scope.loadServiceList();
	
    $scope.sendMail = function() {
    	if ($scope.excelexport) {

        ngDialog.open({
            template : 'myModalContent',
            scope : $scope,
            filter : $filter
        });
        
    	} else {
            logger.logError("Please Export Excel");
        }
    }
    
    
    $scope.getemployeeMail = function() {

    $http.get('voyage/scheduleVoyage/getEmployeeEmail?service_code=IMR').success(function (datas) {

        $scope.employeeList = [];

        angular.forEach(datas.agentList, function(value) {
            $scope.employeeList.push(value);
        });

    })
    .error(function () {
        logger.logError("Error loading services");
    });
    
 
    }
    
    $scope.getemployeeMail();
    
    $scope.selectAll = false;

    $scope.toggleSelectAll = function (isChecked) {
        angular.forEach($scope.employeeList, function (emp) {
            emp.checked = isChecked;
        });
    };
    
    $scope.onRowSelectionChange = function () {

        $scope.$evalAsync(function () {

            var allSelected = true;

            angular.forEach($scope.employeeList, function (emp) {
                if (!emp.checked) {
                    allSelected = false;
                }
            });

            $scope.selectAll = allSelected;
        });
    };
    
    $scope.checkMail = function(emailIds) {
        var ids = [];
        var regex = /^[a-zA-Z0-9._-]+@[a-zA-Z0-9.-]+\.[a-zA-Z]{2,5}$/;
        var isValid = true;

        // CLEAN INPUT WITHOUT CHANGING YOUR LOGIC
        emailIds = emailIds.trim().replace(/^"+|"+$/g, '');

        if (emailIds.indexOf(',') != -1) {
            ids = emailIds.split(',');
            for (var index in ids) {

                // CLEAN EACH ITEM (THIS FIXES YOUR ISSUE)
                var email = ids[index].trim().replace(/^"+|"+$/g, '');

                if (!regex.test(email)) {
                    isValid = false;
                    break;
                }
            }
        } else {

            // CLEAN SINGLE EMAIL
            emailIds = emailIds.trim().replace(/^"+|"+$/g, '');

            isValid = regex.test(emailIds);
        }

        return isValid;
    };
    
    $scope.vesselHeader = {
            vesselName : '',
            vesselCode : '',
            serviceCode : '',
            remarks : ''
        };
    
    $scope.mailConform = function() {
        debugger;
        var isValidEmail=true;
        $scope.checkedEmpList=[];
        
        $scope.vesselHeader.serviceCode='IMR';
        var empList=angular.copy($scope.employeeList);
        angular.forEach(empList, function(value, key) {
            if (value.checked == true) {
               
                if (value.checked == true) {
                   
                    if($scope.checkMail(value.emailId)){
//                        if(value.emailId.indexOf(',') != -1){
//                            var mailIds=value.emailId.split(',');
//                            for(var index in mailIds){
//                                value.emailId=mailIds[index];
//                                 $scope.checkedEmpList.push(angular.copy(value));
//                            }
//                        }else{
//                             $scope.checkedEmpList.push(value);
//                        }
                    	if (value.emailId.indexOf(',') !== -1) {
                    	    var mailIds = value.emailId.split(',');
                    	    angular.forEach(mailIds, function(email) {
                    	        var copy = angular.copy(value);
                    	        copy.emailId = email.trim();
                    	        $scope.checkedEmpList.push(copy);
                    	    });
                    	} else {
                    	    $scope.checkedEmpList.push(angular.copy(value));
                    	}

                    }else{
                        isValidEmail=false;
                    }
                    
                }
            }
        })
       
             
        if ($scope.excelexport) {
            if(isValidEmail){
                if ($scope.checkedEmpList.length > 0) {
               
                    var req = {
                    	    employeeList: $scope.checkedEmpList,
                    	    vesselHeader: $scope.vesselHeader
                    	};
                    
                $http.post('voyage/scheduleVoyage/sendMail', req).success(function(data) {
                    if (data == true) {
                        ngDialog.closeAll();
                        logger.logSuccess('Mail Sending Successfully.');

                    } else {
                        logger.logSuccess('Mail Not Sending.')
                    }
                })
                }else{
                    logger.logError("Please enter valid mail id");
                }
            } else {
                logger.logError("Please Select the Customer");
            }
        } else {
            logger.logError("Please Export Excel");
        }
               
    }
    
    
    $scope.formreset = function(){
		$state.reload();
	}
    
    
    $scope.getVesselTypeName = function(code) {
        const map = {
            'S': 'Owned - MARSALINER',
            'O': 'Owned - Chartered out',
            'C': 'Chartered - MARSALINER',
            'J': 'JV Operated',
            'T': 'Third Party',
            'R': 'Owners Trading',
            'U': 'Owners - ThirdParty',
            'V': 'Owned Tonnage'
        };

        return map[code] || code;
    };
    
    
//    $scope.exportData = function() {
//    	var vesselId = encodeURIComponent($scope.vesselUtil.vesselId);
//    var serviceId = encodeURIComponent($scope.vesselUtil.sectorId);
//
//    var myURL = 'voyage/scheduleVoyage/exportExcelNew'
//              + '?vesselId=' + vesselId
//              + '&serviceId=' + serviceId;
//
//    $http({
//        url: myURL,
//        method: 'POST'   // method can remain POST
//    })
//    .success(function (data) {
//
//        $("#tbPdfExport").bind('click', function() {
//            isExported = true;
//        });
//
//        $('#tbPdfExport').simulateClick('click');
//
//    })
//    .error(function (data) {
//        console.error("Export failed:", data);
//    });
//}

  $scope.excelexport=false;  
//    $scope.exportData = function () {
//
//        var vesselId = $scope.vesselUtil.vesselId;
//
//        // 🔴 If no vessel selected, take ALL vessel IDs
//        if (!vesselId || vesselId.trim() === '') {
//
//            var allIds = "";
//
//            angular.forEach($scope.vesselList, function (item) {
//                allIds += allIds === "" 
//                    ? "'" + item.id + "'" 
//                    : ",'" + item.id + "'";
//            });
//
//            vesselId = allIds;
//        }
//
//        var encodedVesselId = encodeURIComponent(vesselId);
//        var serviceId = encodeURIComponent($scope.vesselUtil.sectorId);
//
//        var myURL = 'voyage/scheduleVoyage/exportExcelNew'
//                  + '?vesselId=' + encodedVesselId
//                  + '&serviceId=' + serviceId;
//
//        $http({
//            url: myURL,
//            method: 'POST'
//        })
//        .success(function (data) {
//        	 $scope.excelexport=true;
//            $("#tbPdfExport").bind('click', function () {
//                isExported = true;
//               
//            });
//
//            $('#tbPdfExport').simulateClick('click');
//
//        })
//        .error(function (data) {
//            console.error("Export failed:", data);
//        });
//    };
  $scope.excelexport = false;

  $scope.exportData = function () {

      var vesselId = $scope.vesselUtil.vesselId;
      var serviceId = $scope.vesselUtil.sectorId;

      var isVesselEmpty = (!vesselId || vesselId.trim() === '');
      var isServiceEmpty = (!serviceId || serviceId.trim() === '');

      var myURL = "";

      // 🔴 CASE 1: BOTH EMPTY → Call BULK endpoint
      if (isVesselEmpty && isServiceEmpty) {

          myURL = 'voyage/scheduleVoyage/exportExcelBulk';

      } 
      // 🟢 CASE 2: Normal Export
      else {

          // If vessel not selected → take ALL vessel IDs
          if (isVesselEmpty) {

              var allIds = "";

              angular.forEach($scope.vesselList, function (item) {
                  allIds += allIds === ""
                      ? "'" + item.id + "'"
                      : ",'" + item.id + "'";
              });

              vesselId = allIds;
          }

          var encodedVesselId = encodeURIComponent(vesselId);
          var encodedServiceId = encodeURIComponent(serviceId || "");

          myURL = 'voyage/scheduleVoyage/exportExcelNew'
                + '?vesselId=' + encodedVesselId
                + '&serviceId=' + encodedServiceId;
      }

      $http({
          url: myURL,
          method: 'POST'
      })
      .success(function (data) {

          $scope.excelexport = true;

          $("#tbPdfExport").bind('click', function () {
              isExported = true;
          });

          $('#tbPdfExport').simulateClick('click');
      })
      .error(function (data) {
          console.error("Export failed:", data);
      });
  };
    

	
});
