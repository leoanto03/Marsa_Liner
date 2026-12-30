'use strict';

app.controller('clInstallmentAddCntrl',function($scope, $rootScope, $http, $location, 
        logger, $log, ngDialog, $modal, utilsService,$filter, $window,$stateParams,$state,sharedProperties,
        validationService,toaster){
  
    $scope.rowCollection = [];
    $scope.itemsByPage = 150;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.clVesselList = [];
    $scope.apprTotal = 0;
   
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
            files : []
    };
    
    $scope.clPeriodListDtl ={
            amount:0,
            approvedBy:'',
            insuranceTypeId:'',
            invoiceNo:'',
            clApprovalDtlId:'',
            clApprovalId:'',
            clDate:'',
            pamount:'',
            pramount:'',
            prpamount:'',
            remarks:'',
            select:'',
            status:'',
            vesselName:'',
            purchaseInvNO:'',
            quarter:'',
            instalment:'',
            totalDtlAmt:''
    };

	$scope.files = [];
    
    $http.get('app/clapproval/getCLVessel').success(function(data){
        $scope.clVesselList = data.commonUtilityBean
    })

    $scope.instalment = [{id:'1st',text:'1st'},{id:'2nd',text:'2nd'},{id:'3rd',text:'3rd'},{id:'4th',text:'4th'},{id:'5th',text:'5th'}];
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
    
	$scope.$watch('clPeriodListDtl.vesselName', function(newValue, oldValue) {
		if (newValue != null && newValue != '' && newValue != undefined) {
			$http.post('app/clapproval/getClBasedOnVslPeriod?year=' + $scope.clApproval.year + '&period=' + $scope.clApproval.period + '&vessel=' + newValue).success(function(data) {
				$scope.clPeriodListDtl.pamount = data.lohPeriodList[0].pamount;
				$scope.clPeriodListDtl.insuranceTypeId = data.lohPeriodList[0].insuranceTypeId;
				$scope.clPeriodListDtl.clApprovalDtlId = data.lohPeriodList[0].clApprovalDtlId;
				$scope.clPeriodListDtl.status = data.lohPeriodList[0].status;
				$scope.clPeriodListDtl.totalDtlAmt = data.lohPeriodList[0].totalDtlAmt;
			});
		}
    });


    $scope.cancel = function() {
         $state.go('app.insurance.clCover.installmentlist');
    }

    $scope.save = function(clApprovalForm) {
        debugger;
        $scope.clApproval.clDetailList = [];
        //$scope.lohPeriodListDtl.quarter=$scope.lohApproval.period.text;
        $scope.clApproval.clDetailList.push($scope.clPeriodListDtl);
        console.log("SAVE LOH");
        console.log($scope.clApproval);
        $http.post("app/clapproval/saveClNewScreen", $scope.clApproval).success(function(data) {
            if (data.success == true) {
				logger.logSuccess("Saved Successfully!");
				if ($scope.files.length > 0) {
					for (var i = 0; i < $scope.files.length; i++) {
						angular.forEach($scope.files[i], function(files, index) {
							var frmData = new FormData();
							frmData.append("file", files);
							frmData.append("insuranceID", data.insDtlID);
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
                $scope.cancel();
			} else {
				if (data.message != null && data.message != undefined && data.message != '') {
					logger.logError(data.message);
				} else {
					logger.logError("Not Saved!");
				}
            }
        });
    }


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
});


