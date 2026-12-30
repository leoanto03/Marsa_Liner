'use strict';
app.controller('clInstallmentCntrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, 
        $modal, utilsService, $window,$state,sharedProperties,$timeout,toaster,$controller) {

	$scope.isDelete = false;
    //$scope.pageCounters = [14, 16, 17, 18, 150, 500, 1000 ];

    $scope.offsetCount = 0;
    $scope.limitCount = 1000;

    $scope.itemsByPage = 150;
    
    $scope.emptyObject={};

    $scope.clApproval = {
            insuranceMasterId:0,
            brokerCode:0,
            clubCode:'',
            fromDate:'',
            toDate:'',
            noOfDays:0,
            minNoOfDays:0,
            ratePni:0,
            premiumPni:0,
            rateDthhnm:0,
            premiumDthhnm:0,
            valueFdnd:0,
            premiumFdnd:0,
            valueBunker:0,
            rateBunker:0,
            premiumBunker:0,
            totalPremium:0,
            perDayPremium:0,
            grt:0,
            insuranceTypeId:0,
             
            vesselName:'',
            quarter1:'',
            quarter2:'',
            quarter3:'',
            quarter4:'',
            instalment:'',
            year:'',
            sum:'',
            premium:'',
    };

	$scope.instalment = [{id:1,text:'Instalment - 1'},{id:2,text:'Instalment - 2'},{id:3,text:'Instalment - 3'},{id:4,text:'Instalment - 4'},{id:5,text:'Instalment - 5'}];
    $scope.periodList = [ {id : 'P&I',text : 'P&I'}, {id : 'DTH',text : 'DTH'}, {id : 'FD&D',text : 'FD&D'}, {id : 'Bunker',text : 'Bunker'}, {id : 'Credit Note',text : 'Credit Note'}];
    $scope.vesselNamelist = [];
    $scope.yearsListDrop=[];
    var d = new Date();
    var n = d.getFullYear();
    for(var i=2015;i<=n+3;i++){
        var year={};
        year=i;
        $scope.yearsListDrop.push(year);
    }

	$scope.clApproval.year = $scope.yearsListDrop.indexOf(n);
	$scope.clApproval.year = $scope.yearsListDrop[$scope.clApproval.year];
    $scope.clApproval.period = 1;
    
    $http.get('app/clapproval/getCLVessel').success(function(data){
        $scope.clVesselList = data.commonUtilityBean
    })

    $scope.fileUpload = function() {
        ngDialog.close();
        ngDialog.open({
            template : 'fileUpload',
            scope : $scope
        });
    };

    $scope.downloadFile=function(){
        $("#tbPdfExport").bind('click', function() {
        });
        $('#tbPdfExport').simulateClick('click');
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

    $rootScope.closeFileDialog = function() {
        ngDialog.close();
    };

    $scope.downloadNewFile = function(id,path,filename) {
        $window.open(path+"/"+filename, 'MARSALINER', 'height=700,width=750,top=100,left=100,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
    }

    $scope.loadSubList=function(rowIndex){
        if(!$scope.lohApprovedDetailList[rowIndex].subListStatus){
                $scope.lohApprovedDetailList[rowIndex].subListStatus=true;
        }else{
            $scope.lohApprovedDetailList[rowIndex].subListStatus=false;
        }
        
      };

    $rootScope.fileupload = function() {
        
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
                $.ajax({
                    type : "POST",
                    url : "app/clapproval/uploadfile",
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
    
    $rootScope.uploadFile = function(element){
        $scope.excelfile = element.files[0];
    }

	$scope.resetData = function() {
		$scope.clApproval.vessel = '';
		$scope.getClList();
	}

	
    $scope.getClList = function() {  
        if($scope.clApproval.year != null && $scope.clApproval.year !=''){         
        var url = 'app/clapproval/clFullList?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount +'&year=' + $scope.clApproval.year+'&vessel=' + $scope.clApproval.vessel;       
        $http.get(url).success(function(lohApprovalResultBean) {
                $scope.rowCollection = lohApprovalResultBean.insuraneLohList;
                $scope.lohApprovedDetailList = lohApprovalResultBean.lohAprdDetailList;
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });  
        } else{
            logger.logError("Please select year");
        }      
    }
	$scope.getClList(); 	

    $scope.add  = function(){
        $state.go('app.insurance.clCover.installmentadd');
    };

	$scope.approvedList = function() {
		if ($scope.clApproval.year != null && $scope.clApproval.year != '') {
			$location.url('/insurance/clapprovedList?year=' + $scope.clApproval.year + '&vsl=' + $scope.clApproval.vessel);
		} else {
			logger.logError("Please select year");
		}
	}

    $('#fromDate').datetimepicker({
        format : 'DD/MM/YYYY',
       
    })
    
     $('#toDate').datetimepicker({
        format : 'DD/MM/YYYY',
       
    })
    
	$scope.popInfo = function(tbappObj) {
		var url = 'app/clapproval/clFullList?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount + '&year=' + $scope.clApproval.year + '&vessel=' + tbappObj.vesselName;
		$http.get(url).success(function(lohApprovalResultBean) {
			$scope.displayedCollectionNew = lohApprovalResultBean.insuraneLohList;
			$scope.pendingDtlListPopUp = lohApprovalResultBean;
			$http.get('app/clapproval/approvedList?year=' + $scope.clApproval.year + '&vessel=' + tbappObj.vesselName).success(function(data) {
				$scope.approvedListVslList = data.approvedListVsl;
				$scope.apprTotal = 0;
				$scope.apprCNTotal = 0;
				for (var i = 0; i < $scope.approvedListVslList.length; i++) {
					if ($scope.approvedListVslList[i].quarter != null && $scope.approvedListVslList[i].quarter != '' 
						&& $scope.approvedListVslList[i].quarter != undefined && $scope.approvedListVslList[i].quarter == 'Credit Note') {
						$scope.apprCNTotal = $scope.apprCNTotal + $scope.approvedListVslList[i].amount;
					} else {
						$scope.apprTotal = $scope.apprTotal + $scope.approvedListVslList[i].amount;
					}
				}
				$scope.callDialog($scope, tbappObj, $scope.rowCollection, $scope.clApproval.year, tbappObj.vesselName, $http, ngDialog, logger, sharedProperties, toaster, $rootScope)
			}).error(function(data) {
				logger.logError("Error Please Try Again");
			});
		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});
    }
    
    $scope.callDialog = function($scope, tbappObj,hdrList,year,vessel, $http, ngDialog, logger, sharedProperties, toaster, $rootScope){
        ngDialog.open({
            scope : $scope,
            template : 'views/insurance/master/clCoverInstallment/CLinfoPop',
            controller : $controller('PopAddCtrl', {
                $scope : $scope,
                tbappObj : $scope.pendingDtlListPopUp,
                hdrList : hdrList,
                apprTotal : $scope.apprTotal,
                apprCNTotal : $scope.apprCNTotal,
                year : year,
                vessel : vessel,
                $http : $http,
                ngDialog : ngDialog,
                logger : logger,
                sharedProperties : sharedProperties,
                toaster : toaster,
                $rootScope : $rootScope
            }),
//            className : 'ngdialog-theme-plain',
            showClose : false,
            closeByDocument : false,
            closeByEscape : false
//            preCloseCallback : $scope.getList
        });
    }
    
    $scope.uploadFiles = function(tbappObj) {
		$scope.callDialogUploadFile($scope, tbappObj, $scope.rowCollection, $scope.clApproval.year, tbappObj.vesselName, $http, ngDialog, logger, sharedProperties, toaster, $rootScope)
    }
    
    $scope.fileUploadPDF = function(rowObject) {
        var isOpenModal = true;
        $scope.tempRowObject = rowObject;
        if (isOpenModal) {
            ngDialog.close();
            ngDialog.open({
                template : 'clfileUpload',
                scope : $scope
            });
        }

    }
    
	$rootScope.uploadCLFile = function() {
		ngDialog.close();
		var excelfile = $scope.excelfile;
		if (excelfile != undefined && excelfile != null) {
			var fileExtension = excelfile.name;
			var fName = [];
			fName = fileExtension.split(".");
			for (var i = 1; i < fName.length; i++) {
				var frmData = new FormData();
				frmData.append("file", excelfile);
				frmData.append("insuranceID", $scope.tempRowObject.clApprovalDtlId);
				$.ajax({
					type: "POST",
					url: "app/clapproval/saveuploadfile",
					data: frmData,
					contentType: false,
					processData: false,
					success: function(result) {
						if (result.success) {
							logger.logSuccess('Uploaded Sucessfully!');
							$scope.getClList(); 	
						} else {
							logger.logError('Unable to upload');
						}

					}
				});
			}
		} else {
			logger.logError('File not valid!');
		}
    }
    
    $scope.callDialogUploadFile = function($scope, tbappObj,hdrList,year,vessel, $http, ngDialog, logger, sharedProperties, toaster, $rootScope){
        ngDialog.open({
            scope : $scope,
            template : 'views/insurance/master/clCoverInstallment/CLFileUploadPopup',
            controller : $controller('fileUploadCtrl', {
                $scope : $scope,
                tbappObj : $scope.pendingDtlListPopUp,
                hdrList : hdrList,
                apprTotal : $scope.apprTotal,
                apprCNTotal : $scope.apprCNTotal,
                year : year,
                vessel : vessel,
                $http : $http,
                ngDialog : ngDialog,
                logger : logger,
                sharedProperties : sharedProperties,
                toaster : toaster,
                $rootScope : $rootScope
            }),
//            className : 'ngdialog-theme-plain',
            showClose : false,
            closeByDocument : false,
            closeByEscape : false
//            preCloseCallback : $scope.getList
        });
    }
    
    $scope.updateRow = function(clApprovalDtl) {
        $scope.clApproval.clDetailList = [];
        //$scope.lohPeriodListDtl.quarter=$scope.lohApproval.period.text;
        $scope.clApproval.clDetailList.push(clApprovalDtl);
        console.log("editLoh LOH");
        console.log($scope.clApproval);
        $http.post("app/clapproval/editCl", $scope.clApproval).success(function(data) {
            if (data.success == true) {
                logger.logSuccess("Updated Successfully!");
				$scope.getClList();
                $scope.getPeriodList();
            } else {
                logger.logError("Not Saved!");
            }
        });
    }
    
    $scope.deleteRow = function(tbappObj ){
        ngDialog.openConfirm().then(function() {
            var url = 'app/clapproval/deleteCl?clApprovalDtlId=' + tbappObj.clApprovalDtlId;
            $http.get(url).success(function(data) {
                if (data.success == true) {
                    logger.logSuccess("Deleted successfully");
                    $scope.getClList();
                } else {
                    logger.logError("You Can't Delete this Record, Related Data Exist");
                }
            }).error(function(data) {
                logger.logGeneric(data.message, data.type);
                // logger.logSuccess("Error in Delete Vessel Master!");
            });
        }, function(reason) {
            console.log('Modal promise rejected. Reason: ', reason);
        });
    }
    
    $scope.sendMail = function(obj) {
        $http.post('app/clapproval/sendMail',obj).success(function(data){
            console.log(data);
            if(data.success){
                logger.logSuccess("Mail Sent successfully!");
            }else{
                logger.logError("Mail Failed!");
            }
         });
    }   

    $scope.approvedList = function() {
        if($scope.clApproval.year != null && $scope.clApproval.year !='') {
        	$location.url('/instalment/instalmentApprovedList?year=' + $scope.clApproval.year+'&vsl='+$scope.clApproval.vessel);
        } else{
            logger.logError("Please select year");
        }
    }
        
});

app.controller('PopAddCtrl', function($scope, tbappObj,hdrList,apprTotal,apprCNTotal,year,vessel, $http, ngDialog, logger, $injector, sharedProperties, toaster, $rootScope, validationService, $location, $controller) {
    var count=0;
    $scope.subjectList = [];
    $scope.tmpAppr = tbappObj;
    $scope.apprTotal = apprTotal;
    $scope.apprCNTotal = apprCNTotal;
    $scope.cancelpop = function() {
        ngDialog.close();
    };

	$scope.popInfoInner = function(tbappObj) {
		var url = 'app/clapproval/clFullList?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount + '&year=' + $scope.clApproval.year + '&vessel=' + vessel;
		$http.get(url).success(function(lohApprovalResultBean) {
			$scope.displayedCollectionNew = lohApprovalResultBean.insuraneLohList;
			$scope.pendingDtlListPopUp = lohApprovalResultBean;
			$http.get('app/clapproval/approvedList?year=' + $scope.clApproval.year + '&vessel=' + vessel).success(function(data) {
				$scope.approvedListVslList = data.approvedListVsl;
				$scope.apprTotal = 0;
				$scope.apprCNTotal = 0;
				for (var i = 0; i < $scope.approvedListVslList.length; i++) {
					if ($scope.approvedListVslList[i].quarter != null && $scope.approvedListVslList[i].quarter != '' 
						&& $scope.approvedListVslList[i].quarter != undefined && $scope.approvedListVslList[i].quarter == 'Credit Note') {
						$scope.apprCNTotal = $scope.apprCNTotal + $scope.approvedListVslList[i].amount;
					} else {
						$scope.apprTotal = $scope.apprTotal + $scope.approvedListVslList[i].amount;
					}
				}
			}).error(function(data) {
				logger.logError("Error Please Try Again");
			});
		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});
    }

    $scope.AprrovePi = function(clApprovalDtl){
        var approveList = [];
			clApprovalDtl.year = $scope.clApproval.year;
            if(clApprovalDtl.clApprovalDtlId != null && clApprovalDtl.clApprovalDtlId != '' && clApprovalDtl.status == 0){
                approveList.push(clApprovalDtl);
            }
            var resultBean = {
                clDetailList : approveList
            };
            if(approveList.length > 0){
                console.log(resultBean);
                $http.post('app/clapproval/approveCl', resultBean).success(function(lohApprovalResultBean) {
                    if(lohApprovalResultBean.success == true){
                        logger.logSuccess("Approved Successfully");
                        $scope.popInfoInner();
                    }else{
						if (lohApprovalResultBean.message != null && lohApprovalResultBean.message != undefined && lohApprovalResultBean.message != '') {
                        	logger.logError(lohApprovalResultBean.message);
						} else {
                        	logger.logError("Error Please Try Again");
						}
                    }
                }).error(function(data) {
                    logger.logError("Error Please Try Again");
                });
            }else{
                logger.logError("Please Select Checkbox to Approve");
            }        
    }
});

app.controller('instalmentApproveCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, 
        $modal, utilsService, $window,$state,sharedProperties,$timeout,toaster,$controller) {
	
	$scope.clApproval = {
            insuranceMasterId:0,
            brokerCode:0,
            clubCode:'',
            fromDate:'',
            toDate:'',
            noOfDays:0,
            minNoOfDays:0,
            ratePni:0,
            premiumPni:0,
            rateDthhnm:0,
            premiumDthhnm:0,
            valueFdnd:0,
            premiumFdnd:0,
            valueBunker:0,
            rateBunker:0,
            premiumBunker:0,
            totalPremium:0,
            perDayPremium:0,
            grt:0,
            insuranceTypeId:0,
             
            vesselName:'',
            quarter1:'',
            quarter2:'',
            quarter3:'',
            quarter4:'',
            instalment:'',
            year:'',
            sum:'',
            premium:'',
    };

	$scope.instalment = [{id:1,text:'Instalment - 1'},{id:2,text:'Instalment - 2'},{id:3,text:'Instalment - 3'},{id:4,text:'Instalment - 4'},{id:5,text:'Instalment - 5'}];
    $scope.periodList = [ {id : 'P&I',text : 'P&I'}, {id : 'DTH',text : 'DTH'}, {id : 'FD&D',text : 'FD&D'}, {id : 'Bunker',text : 'Bunker'}, {id : 'Credit Note',text : 'Credit Note'}];
    $scope.vesselNamelist = [];
    $scope.yearsListDrop=[];
    var d = new Date();
    var n = d.getFullYear();
    for(var i=2015;i<=n+3;i++){
        var year={};
        year=i;
        $scope.yearsListDrop.push(year);
    }

	$scope.clApproval.year = $scope.yearsListDrop.indexOf(n);
	$scope.clApproval.year = $scope.yearsListDrop[$scope.clApproval.year];
    $scope.clApproval.period = 1;
    
    $http.get('app/clapproval/getCLVessel').success(function(data){
        $scope.clVesselList = data.commonUtilityBean
    })

    var approvedListyear =$location.search().year;
    var approvedListVsl =$location.search().vsl;
    if(approvedListyear != null && approvedListyear != undefined){
        
        $http.get('app/clapproval/approvedList?year=' + approvedListyear+'&vessel='+approvedListVsl).success(function(data) {
            
            $scope.rowCollection = data.approvedList;
            $scope.approvedListVslList = data.approvedListVsl;
            for(var i =0;i<$scope.approvedListVslList.length;i++){
                $scope.apprTotal=$scope.apprTotal+$scope.approvedListVslList[i].amount;
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        
    }

    $scope.backToClApproval = function() {
        $state.go('app.insurance.clCover.installmentlist');
    }


	$scope.getApprovedList = function() {
		$http.get('app/clapproval/ApprovedListWithFilter?year=' + $scope.clApproval.year + '&vessel=' + $scope.clApproval.vessel + '&fromDate=' + $scope.clApproval.fromDate + '&toDate=' + $scope.clApproval.toDate).success(function(data) {

			$scope.rowCollection = data.approvedList;
			$scope.approvedListVslList = data.approvedListVsl;
			for (var i = 0; i < $scope.approvedListVslList.length; i++) {
				$scope.apprTotal = $scope.apprTotal + $scope.approvedListVslList[i].amount;
			}
		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});
    }
    
});


app.controller('fileUploadCtrl', function($scope, tbappObj,hdrList,apprTotal,apprCNTotal,year,vessel, $http, ngDialog, logger, $injector, sharedProperties, toaster, $rootScope, validationService, $location, $controller) {
	
	$scope.files = [];
    var dropzone = false; //is dropzone used? True or false. Default - false. True if used.
    var total_bytes_uploaded = 0;
    var limit_size = 512000;  // 500 KB * 1024 byte/KB = 512000 bytes.



    // DROP ZONE
    function handleFileSelect2(evt) {
        //total_bytes_uploaded = 0;
        evt.stopPropagation();
        evt.preventDefault();
        dropzone = true;
        handleFileSelect3(evt, dropzone);
        dropzone = false;
    }

    function handleDragOver(evt) {
        evt.stopPropagation();
        evt.preventDefault();
        evt.dataTransfer.dropEffect = 'copy'; // Explicitly show this is a copy.
    }

    // Setup the Drag n' Drop listeners.
//    var dropZone = document.getElementById('drop_zone');
//    dropZone.addEventListener('dragover', handleDragOver, false);
//    dropZone.addEventListener('drop', handleFileSelect2, false);
    
    var dropZone = document.getElementById('drop_zone');
    if(dropZone){
        dropZone.addEventListener('dragover', handleDragOver, false);
        dropZone.addEventListener('drop', handleFileSelect2, false); 
    }





    // PROGRESS BAR
    var reader;
    var progress = document.querySelector('.percent');

    function updateProgress(evt) {
        // evt is a ProgressEvent.
        if (evt.lengthComputable) {
            var percentLoaded = Math.round((evt.loaded / evt.total) * 100);
            // Increase the progress bar length.
            if (percentLoaded < 100) {
                progress.style.width = percentLoaded + '%';
                progress.textContent = percentLoaded + '%';
            }
        }
    }

    function abortRead() {
        reader.abort();
    }

    function errorHandler(evt) {
        switch (evt.target.error.code) {
            case evt.target.error.NOT_FOUND_ERR:
                alert('File Not Found!');
                break;
            case evt.target.error.NOT_READABLE_ERR:
                alert('File is not readable');
                break;
            case evt.target.error.ABORT_ERR:
                break; // noop
            default:
                alert('An error occurred reading this file.');
        }
    }

    function handleFileSelect3(evt, dropzone) {
        debugger;
        total_bytes_uploaded = 0;   //reset total bytes counting
        if(dropzone==true){
            var dropbox_files = evt.dataTransfer.files; //evt.dataTransfer.files not available inside reader.onload, so store this here.
        }
        // Reset progress indicator on new file selection.
        progress.style.width = '0%';
        progress.textContent = '0%';
        reader = new FileReader();
        reader.onerror = errorHandler;
        reader.onprogress = updateProgress;
        reader.onabort = function (e) {
            alert('File read cancelled');
        };
        reader.onloadstart = function (e) {
            document.getElementById('progress_bar').className = 'loading';
        };
        reader.onload = function (e) {
            // Ensure that the progress bar displays 100% at the end.
            progress.style.width = '100%';
            progress.textContent = '100%';
            setTimeout("document.getElementById('progress_bar').className='';", 2000);
            
            //fill result file-list for 3-rd example
            //___BEGIN___
            var files = (dropzone==true)? dropbox_files : evt.target.files; // FileList object
            
            // files is a FileList of File objects. List some properties.
            var output = [];
            for (var i = 0, f; f = files[i]; i++) {
                total_bytes_uploaded = total_bytes_uploaded+f.size;
                output.push('<li><strong>', escape(f.name), '</strong> (', f.type || 'n/a', ') - ',
                f.size, ' bytes, last modified: ',
                f.lastModifiedDate ? f.lastModifiedDate.toLocaleDateString() : 'n/a',
                    '</li>');
            }
            debugger;
            if(files.length >0){
            $scope.files.push(files);
            }
            
            //filelist generated...
            
            if(total_bytes_uploaded>limit_size){
                //add oversize notification...
                output.push('<li><strong><font color="red">total_size (',total_bytes_uploaded,' bytes) > limit_size (',limit_size,' bytes)</font></string></li>');
            }
            document.getElementById('file_list3').innerHTML = '<ul>' + output.join('') + '</ul>';
            //___END___
        };
        
        // Read in the file as a binary string.
        if(dropzone!=true && typeof evt.target.files[0] == 'undefined'){}//if not dropzone, but no any files, maybe selected empty file... Do nothing in this case...
        else{//else, try to read
            reader.readAsBinaryString(
                (dropzone==true)                    //if files uploaded using dropzone
                    ?   evt.dataTransfer.files[0]   //read this
                    :   evt.target.files[0]         //if by selecting files - read this.
            );
        }
    }

//    document.getElementById('files1').addEventListener('change', handleFileSelect3, false);
    var dropZone1 = document.getElementById('files1');
    if(dropZone1){
        addEventListener('change', handleFileSelect3, false);
    } 
    $scope.saveFileUpload = function() {
	if ($scope.files.length > 0) {
					for (var i = 0; i < $scope.files.length; i++) {
						angular.forEach($scope.files[i], function(files, index) {
							var frmData = new FormData();
							frmData.append("file", files);
							frmData.append("insuranceID", tbappObj.insDtlID);
							$.ajax({
								type: "POST",
								url: "app/clapproval/saveuploadfile",
								data: frmData,
								contentType: false,
								processData: false,
								success: function(result) {
								}
							});
						});
					}

				}
    }
    $scope.cancelfileUpload = function() {
        ngDialog.close();
    };
});

