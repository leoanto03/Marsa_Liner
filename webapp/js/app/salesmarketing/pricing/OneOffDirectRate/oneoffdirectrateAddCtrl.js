'use strict';
app.controller('OneOffDirectRateAddCtrl', function($scope, $rootScope, sharedProperties, logger, $http, $filter, $location, $stateParams, validationService, toaster, $window, $timeout, ngDialog, $controller) {

	$scope.oneOff = {
		odrId: '',
		customerName: '',
		custCategory: '',
		poliso: '',
		podiso: '',
		pol: '',
		pod: '',
		conType: '',
		vessel: '',
		service : '',
		activity : '',
		voyage: '',
		sailingDate: '',
		vTues: '',
		type: '',
		conSize: '',
		files: [],
		fileList: [],
		shipment: '',
		utilization: '',
		ladenType: '',
		status: 'S',

		oneOffDetail: [],
	mailcontent :'',
	    content:'',
	};



	$scope.edit = false;
	$scope.mloList = [];
	$scope.polisoList = [];
	$scope.podisoList = [];
	$scope.typeList = [{
		id: 'ONE OFF',
		text: 'ONE OFF'
	}, {
		id: 'ONGOING',
		text: 'ONGOING'
	}];
	$scope.containerTypeList = [{
		id: 'IMCO',
		text: 'IMCO'
	}, {
		id: 'REEFER',
		text: 'REEFER'
	}, {
		id: 'GP',
		text: 'GP'
	}, {
		id: 'TANK',
		text: 'TANK'
	}, 
    {
        id: 'FLEXI',
        text: 'FLEXI'
    }
	
	
	
	];$scope.oneOff
	$scope.termsofshipmentList = [{
		id: 'DIRECT',
		text: 'DIRECT'
	}, {
		id: 'CYFO',
		text: 'CYFO'
	}, {
		id: 'TBL',
		text: 'TBL'
	}];
	$scope.custCategoryList = [{
		id: 'CAT_A',
		text: 'CAT A'
	}, {
		id: 'CAT_B_NVOCC',
		text: 'CAT B NVOCC'
	}, {
		id: 'CAT_B_MLO',
		text: 'CAT B MLO'
	}, {
		id: 'CAT_C_SPL',
		text: 'CAT C SPL'
	}, {
		id: 'CAT_C',
		text: 'CAT C'
	}];
	$scope.polList = [];
	$scope.podList = [];
	$scope.containerSizeList = [{
		id: '20',
		text: '20'
	}, {
		id: '40',
		text: '40'
	}, {
		id: 'TEU',
		text: 'TEU'
	}];
	$scope.vesselList = [];
	$scope.voyageList = [];
	$scope.ladenTypeList = [{
		id: 'LADEN',
		text: 'LADEN'
	}, {
		id: 'EMPTY',
		text: 'EMPTY'
	}];
	
	/*$scope.status=function(){
	    if($scope.oneOff.status=='S'){
	    $scope.oneOff.mailcontent=$scope.oneOff.customerName;
	    }
	}*/

	$scope.getDropdownvalue = function() {

		$http.get('app/Quotation/getMloMaster').success(function(datas) {
			$scope.mloList = datas.lQuotationBean;
		}).error(function(datas) {
		});

		$http.get('app/commonUtility/getVessel').success(function(datas) {
			$scope.vesselList = datas;
		}).error(function(datas) {
		});

		$http.get('app/oneOffDirect/getPortISoCodeList').success(function(data) {
			$scope.polisoList = data.portIsoList;
		}).error(function(datas) {
		});

		$http.get('app/commonUtility/getPortISoCodeList').success(function(data) {
			$scope.podisoList = data;
		}).error(function(datas) {
		});

	};
	
	/*  $scope.$watch('oneOff.customerName', function(newValue, oldValue) {
	      if($scope.oneOff.status=='S'){
	          $scope.oneOff.mailcontent=newValue;
	          }
	    });*/

	$scope.$watch('oneOff.vessel', function(newValue, oldValue) {
		if (newValue != '' && newValue != undefined) {
			$http.get('app/commonUtility/voyageList?vesselCode=' + newValue).success(function(datas) {
				// $scope.voyageList=[];
				$scope.voyageList = datas;
				// $scope.quotation.voyage='';
			}).error(function(data) {

			});
		} else {
			$scope.voyageList = [];
			$scope.oneOff.voyage = '';
		}

	});
	
	$scope.$watch('oneOff.voyage', function(newValue, oldValue) {
		if (newValue != '' && newValue != undefined) {
		var url = 'app/finalloadingsummary/fetchingActivityService?voyageCode='+ newValue
				$http.post(url).success(function(result) {
				if (result) {
                $scope.oneOff.service =result.objflsBean.service;
                $scope.oneOff.activity =result.objflsBean.activity;
            }
			}).error(function(data) {

			});
			}

	});
	

	$scope.$watch('oneOff.poliso', function(newValue, oldValue) {
		if (newValue != '' && newValue != undefined) {
			$http.get('app/oneOffDirect/getPortByISO?portIso=' + newValue).success(function(datas) {
				// $scope.voyageList=[];
				$scope.polList = datas.portList;
				// $scope.quotation.voyage='';
			}).error(function(data) {

			});
		} else {
			$scope.polList = [];
			//            $scope.oneOff.pol = '';
		}
	});

	$scope.$watch('oneOff.podiso', function(newValue, oldValue) {
		if (newValue != '' && newValue != undefined) {
			$http.get('app/oneOffDirect/getPortByISO?portIso=' + newValue).success(function(datas) {
				// $scope.voyageList=[];
				$scope.podList = datas.portList;
				// $scope.quotation.voyage='';
			}).error(function(data) {

			});
		} else {
			$scope.podList = [];
			//            $scope.oneOff.pod = '';
		}
	});

	$scope.$watch('oneOff.customerName', function(newValue, oldValue) {

		if (newValue != '' && newValue != undefined&&$scope.oneOff.status=='S') {

			$http.post('app/oneOffDirect/getCustCatgo', newValue).success(function(datas) {

				$scope.customerData = datas;
				/*// $scope.oneOff.mailcontent=$scope.customerData[0].customerName;
				var editor = CKEDITOR.instances['editor1'];
				editor.insertText('your text data');  */
				
			    $scope.emailService.mailcontent="<p><strong>Date :</strong><strong>"+$scope.customerData[0].customerName+"</strong></p>"


				$scope.oneOff.custCategory = $scope.customerData[0].custCategory;
				

			}).error(function(datas) {
				logger.logError("Error Please Try Again");
			});

		}
		
	/*	if($scope.oneOff.status=='S'){
            $scope.oneOff.mailcontent=datas.customerName;
            }*/

	});

	$scope.$watchCollection('[oneOff.pol,oneOff.voyage]', function(newValue, oldValue) {

		if (newValue != '' && newValue != undefined) {
			$http.get('app/oneOffDirect/getSailingDate?pol=' + $scope.oneOff.pol + '&voyage=' + $scope.oneOff.voyage).success(function(datas) {
				$scope.oneOff.sailingDate = datas.sailingDate;
			}).error(function(data) {
			});
		}

	});

	$scope.getDropdownvalue();

	/**
	 * load Detail Table
	 */
	$scope.loadCrTable = function() {
		var crtablerow1 = {};

		crtablerow1 = {
			rateType: 'JV Pool in Rate',
			slotRate: 0,
			ewri: 0,
			baf: 0,
			conttypevalue:0,
			total: 0
			
		};
		$scope.oneOff.oneOffDetail.push(crtablerow1);

		crtablerow1 = {
			rateType: 'Current Rate On File',
			slotRate: 0,
			ewri: 0,
			baf: 0,
			conttypevalue:0,
			total: 0
			
		};
		$scope.oneOff.oneOffDetail.push(crtablerow1);

		crtablerow1 = {
			rateType: 'Last One Off Rate',
			slotRate: 0,
			ewri: 0,
			baf: 0,
			conttypevalue:0,
			total: 0
		};
		$scope.oneOff.oneOffDetail.push(crtablerow1);

		crtablerow1 = {
			rateType: 'Requested Rate(One Off)',
			slotRate: 0,
			ewri: 0,
			baf: 0,
			conttypevalue:0,
			total: 0
		};
		$scope.oneOff.oneOffDetail.push(crtablerow1);

		crtablerow1 = {
			rateType: 'Rate to be Offered',
			slotRate: 0,
			ewri: 0,
			baf: 0,
			conttypevalue:0,
			total: 0
		};
		$scope.oneOff.oneOffDetail.push(crtablerow1);
	}

	$scope.loadCrTable();

	var i = 1;
	var idx = 3;
	var j = 1;

	$scope.requestedRows = function() {
		$scope.loadSubList = function(index, oneOffDetail) {

			if (i < 9) {
				if (oneOffDetail[idx].rateType == 'Requested Rate(One Off)') {

					var obj = {

						rateType: 'Request ' + [i] + '- Requested Rate(One Off) ',
						slotRate: 0,
						ewri: 0,
						baf: 0,
						conttypevalue:0,
						total: 0,
						copy: true,
						original: false,
					}

					index++;


					$scope.oneOff.oneOffDetail.copy = true;
					$scope.oneOff.oneOffDetail.original = true;
					$scope.oneOff.oneOffDetail.splice(index, 0, obj);

				} else {

					index = idx + 1;

					var obj = {

						rateType: 'Request ' + [i] + '- Requested Rate(One Off) ',
						slotRate: 0,
						ewri: 0,
						baf: 0,
						conttypevalue:0,
						total: 0,
						copy: true,
						original: false,
					}

					$scope.oneOff.oneOffDetail.copy = true;
					$scope.oneOff.oneOffDetail.original = true;
					$scope.oneOff.oneOffDetail.splice(index, 0, obj);

				}
				i++;
				idx++;

			} else {
				logger.logError("Requested Additional Rows are allowed only upto 8 Rows");
			}
		}

		$scope.loadSubList1 = function(index, oneOffDetail) {


			var newId = oneOffDetail.length - 1;
			if (j < 9) {
				if (oneOffDetail[idx].rateType == 'Rate to be Offered') {

					var obj = {

						rateType: 'Request ' + [j] + '- Rate to be Offered ',
						slotRate: 0,
						ewri: 0,
						baf: 0,
						conttypevalue:0,
						total: 0,
						copy: true,
						original: false,
					}

					index++;


					$scope.oneOff.oneOffDetail.copy = true;
					$scope.oneOff.oneOffDetail.original = true;
					$scope.oneOff.oneOffDetail.splice(index, 0, obj);

				} else {

					index = newId + 2;

					var obj = {

						rateType: 'Request ' + [j] + '- Rate to be Offered ',
						slotRate: 0,
						ewri: 0,
						baf: 0,
						conttypevalue:0,
						total: 0,
						copy: true,
						original: false,
					}

					$scope.oneOff.oneOffDetail.copy = true;
					$scope.oneOff.oneOffDetail.original = true;
					$scope.oneOff.oneOffDetail.splice(index, 0, obj);
				}
				j++;
				newId++;
			} else {
				logger.logError("Requested Additional Rows are allowed only upto 8 Rows");
			}

		}


	}
	$scope.requestedRows();


	$scope.cancel = function() {
		$location.path("/oneoffdirectrate/list");
	};



	$rootScope.uploadFile = function(element) {
		$scope.excelfile = element.files[0];
	}
	$scope.files = [];
	$scope.oneOff.files = [];
	$scope.adduploadfiles = function() {
		var obj = []

		if ($scope.checkundefined($scope.excelfile)) {
			logger.logError("Please select the file");
		} else {
			obj = $filter('filter')($scope.oneOff.files, {
				filename: $scope.excelfile.name
			}, true);
		}

		if (obj != undefined && obj.length > 0) {
			logger.logError($scope.excelfile.name + " same file already added");
		} else {
			$scope.files.push($scope.excelfile);
			$scope.oneOff.files.push({
				filename: $scope.excelfile.name,
				filepath: '',
				odrId: ''
			});

		}

	}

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
	$scope.deleteuploadfiles = function(filename) {
		$scope.tempfiles = [];
		$scope.tempfilename = [];
		angular.forEach($scope.files, function(row, index) {
			if (filename != row.name) {
				$scope.tempfiles.push(row);
			}

		});

		angular.forEach($scope.oneOff.files, function(row, index) {
			if (filename != row.filename) {
				$scope.tempfilename.push(row);
			}

		});
		$scope.files = $scope.tempfiles;
		$scope.oneOff.files = $scope.tempfilename;

	}
	$scope.checkundefined = function(value) {
		var invalid = false;
		if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
			invalid = true;
		}
		return invalid;

	}
	$scope.changeSlotRate = function(val, index) {

		$scope.totalRate($scope.oneOff.oneOffDetail);
	}
	$scope.changeEwriRate = function(val, index) {

		$scope.totalRate($scope.oneOff.oneOffDetail);
	}
	$scope.changeBafRate = function(val, index) {

		$scope.totalRate($scope.oneOff.oneOffDetail);
	}
	
	 $scope.changecontRate = function(val, index) {

	        $scope.totalRate($scope.oneOff.oneOffDetail);
	    }


	$scope.totalRate = function(oneOffDetail) {

		for (var i = 0; i < $scope.oneOff.oneOffDetail.length; i++) {
			var slr = parseFloat($scope.oneOff.oneOffDetail[i].slotRate);
			var ewr = parseFloat($scope.oneOff.oneOffDetail[i].ewri);
			var bafr = parseFloat($scope.oneOff.oneOffDetail[i].baf);
			var cont= parseFloat($scope.oneOff.oneOffDetail[i].conttypevalue);

			$scope.oneOff.oneOffDetail[i].total = (slr) + (ewr) + (bafr) + (cont);
		}
	};


	$scope.save = function(oneOffDirectForm, oneOff) {

		if (new validationService().checkFormValidity($scope.oneOffDirectForm)) {

			var SaveData = $scope.oneOff;

			var myURL = 'app/oneOffDirect/add';
			$http({
				url: myURL,
				data: SaveData,
				method: 'post',
				dataType: 'json',
				headers: {
					'Accept': 'application/json',
					'Content-Type': 'application/json'
				}
			}).success(function(data) {
//				debugger;
				if (data.success == true) {
					if ($scope.files.length > 0) {
						for (var i = 0; i < $scope.files.length; i++) {
							angular.forEach($scope.files[i], function(files, index) {
								var frmData = new FormData();
								frmData.append("file", files);
								frmData.append("odrId", data.odrId);
								$.ajax({
									type: "POST",
									url: "app/oneOffDirect/saveuploadfile",
									data: frmData,
									contentType: false,
									processData: false,
									success: function(result) {
									}
								});
							});
						}

					}
					logger.logSuccess(" Added Successfully");
					$scope.cancel();
				} else {
					logger.logError("Unable to Save, Data Already Exists!");
				}
			}).error(function(data) {
				logger.logError("Unable to Save");
			});

		} else {

			toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.oneOffDirectForm.$validationSummary), 555000, 'trustedHtml');

		}

	};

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
	if (dropZone) {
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
//		debugger;
		total_bytes_uploaded = 0;   //reset total bytes counting
		if (dropzone == true) {
			var dropbox_files = evt.dataTransfer.files; //evt.dataTransfer.files not available inside reader.onload, so store this here.
		}
		// Reset progress indicator on new file selection.
		progress.style.width = '0%';
		progress.textContent = '0%';
		reader = new FileReader();
		reader.onerror = errorHandler;
		reader.onprogress = updateProgress;
		reader.onabort = function(e) {
			alert('File read cancelled');
		};
		reader.onloadstart = function(e) {
			document.getElementById('progress_bar').className = 'loading';
		};
		reader.onload = function(e) {
			// Ensure that the progress bar displays 100% at the end.
			progress.style.width = '100%';
			progress.textContent = '100%';
			setTimeout("document.getElementById('progress_bar').className='';", 2000);

			//fill result file-list for 3-rd example
			//___BEGIN___
			var files = (dropzone == true) ? dropbox_files : evt.target.files; // FileList object

			// files is a FileList of File objects. List some properties.
			var output = [];
			for (var i = 0, f; f = files[i]; i++) {
				total_bytes_uploaded = total_bytes_uploaded + f.size;
				output.push('<li><strong>', escape(f.name), '</strong> (', f.type || 'n/a', ') - ',
					f.size, ' bytes, last modified: ',
					f.lastModifiedDate ? f.lastModifiedDate.toLocaleDateString() : 'n/a',
					'</li>');
			}
//			debugger;
			if (files.length > 0) {
				$scope.files.push(files);
			}

			//filelist generated...

			if (total_bytes_uploaded > limit_size) {
				//add oversize notification...
				output.push('<li><strong><font color="red">total_size (', total_bytes_uploaded, ' bytes) > limit_size (', limit_size, ' bytes)</font></string></li>');
			}
			document.getElementById('file_list3').innerHTML = '<ul>' + output.join('') + '</ul>';
			//___END___
		};

		// Read in the file as a binary string.
		if (dropzone != true && typeof evt.target.files[0] == 'undefined') { }//if not dropzone, but no any files, maybe selected empty file... Do nothing in this case...
		else {//else, try to read
			reader.readAsBinaryString(
				(dropzone == true)                    //if files uploaded using dropzone
					? evt.dataTransfer.files[0]   //read this
					: evt.target.files[0]         //if by selecting files - read this.
			);
		}
	}

	//    document.getElementById('files1').addEventListener('change', handleFileSelect3, false);
	var dropZone1 = document.getElementById('files1');
	if (dropZone1) {
		addEventListener('change', handleFileSelect3, false);
	}
	
	

});

app.controller('OneOffDirectRateEditCtrl', function($scope, $state, $rootScope, $http, $location, logger, $log, ngDialog, utilsService, toaster, validationService, sharedProperties, $filter,$timeout) {

	$scope.odrId = sharedProperties.getObject();

	$scope.edit = true;

	$scope.oneOff = {
		odrId: '',
		customerName: '',
		custCategory: '',
		poliso: '',
		podiso: '',
		pol: '',
		pod: '',
		conType: '',
		vessel: '',
		voyage: '',
		service : '',
		activity:'',
		sailingDate: '',
		vTues: '',
		type: '',
		files: [],
		fileList: [],
		filename: '',
		filePath: '',
		conSize: '',
		shipment: '',
		utilization: '',
		ladenType: '',

		status: 'S',

        oneOffDetail: [],
    mailcontent :'',
        content:'',
	};

	$scope.customerList = [];
	$scope.polisoList = [];
	$scope.podisoList = [];
	$scope.typeList = [{
		id: 'ONE OFF',
		text: 'ONE OFF'
	}, {
		id: 'ONGOING',
		text: 'ONGOING'
	}];
	$scope.containerTypeList = [{
		id: 'IMCO',
		text: 'IMCO'
	}, {
		id: 'REEFER',
		text: 'REEFER'
	}, {
		id: 'GP',
		text: 'GP'
	}, {
		id: 'TANK',
		text: 'TANK'
	}, 
    {
        id: 'FLEXI',
        text: 'FLEXI'
    }
	];
	$scope.termsofshipmentList = [{
		id: 'DIRECT',
		text: 'DIRECT'
	}, {
		id: 'CYFO',
		text: 'CYFO'
	}, {
		id: 'TBL',
		text: 'TBL'
	}];
	$scope.custCategoryList = [{
		id: 'CAT_A',
		text: 'CAT A'
	}, {
		id: 'CAT_B_NVOCC',
		text: 'CAT B NVOCC'
	}, {
		id: 'CAT_B_MLO',
		text: 'CAT B MLO'
	}, {
		id: 'CAT_C_SPL',
		text: 'CAT C SPL'
	}, {
		id: 'CAT_C',
		text: 'CAT C'
	}];
	$scope.polList = [];
	$scope.podList = [];
	$scope.containerSizeList = [{
		id: '20',
		text: '20'
	}, {
		id: '40',
		text: '40'
	}, {
		id: 'TEU',
		text: 'TEU'
	}];
	$scope.vesselList = [];
	$scope.voyageList = [];
	$scope.ladenTypeList = [{
		id: 'LADEN',
		text: 'LADEN'
	}, {
		id: 'EMPTY',
		text: 'EMPTY'
	}];

	$rootScope.uploadFile = function(element) {
		$scope.excelfile = element.files[0];
	}
	$scope.files = [];
	$scope.oneOff.files = [];
	$scope.adduploadfiles = function() {
		var obj = []

		if ($scope.checkundefined($scope.excelfile)) {
			logger.logError("Please select the file");
		} else {
			obj = $filter('filter')($scope.oneOff.files, {
				filename: $scope.excelfile.name
			}, true);
		}

		if (obj != undefined && obj.length > 0) {
			logger.logError($scope.excelfile.name + " same file already added");
		} else {
			$scope.files.push($scope.excelfile);
			$scope.oneOff.files.push({
				filename: $scope.excelfile.name,
				filepath: '',
				odrId: ''
			});

		}

	}

	/*  $scope.downloadNewFile = function(id) {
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
	  }*/
	$scope.deleteuploadfiles = function(filename) {
		$scope.tempfiles = [];
		$scope.tempfilename = [];
		angular.forEach($scope.files, function(row, index) {
			if (filename != row.name) {
				$scope.tempfiles.push(row);
			}

		});

		angular.forEach($scope.oneOff.files, function(row, index) {
			if (filename != row.filename) {
				$scope.tempfilename.push(row);
			}

		});
		$scope.files = $scope.tempfiles;
		$scope.oneOff.files = $scope.tempfilename;

	}
	$scope.checkundefined = function(value) {
		var invalid = false;
		if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
			invalid = true;
		}
		return invalid;

	}

	$scope.changeSlotRate = function(val, index) {

		$scope.totalRate($scope.oneOff.oneOffDetail);
	}
	$scope.changeEwriRate = function(val, index) {

		$scope.totalRate($scope.oneOff.oneOffDetail);
	}
	$scope.changeBafRate = function(val, index) {

		$scope.totalRate($scope.oneOff.oneOffDetail);
	}
	
	 $scope.changecontRate = function(val, index) {

	        $scope.totalRate($scope.oneOff.oneOffDetail);
	    }


	$scope.totalRate = function(oneOffDetail) {

		for (var i = 0; i < $scope.oneOff.oneOffDetail.length; i++) {
			var slr = parseFloat($scope.oneOff.oneOffDetail[i].slotRate);
			var ewr = parseFloat($scope.oneOff.oneOffDetail[i].ewri);
			var bafr = parseFloat($scope.oneOff.oneOffDetail[i].baf);
			 var cont= parseFloat($scope.oneOff.oneOffDetail[i].conttypevalue);

			$scope.oneOff.oneOffDetail[i].total = (slr) + (ewr) + (bafr) + (cont);
		}
	};


	$scope.getDropdownvalue = function() {

		$http.get('app/Quotation/getMloMaster').success(function(datas) {
			$scope.mloList = datas.lQuotationBean;
		}).error(function(datas) {
		});

		$http.get('app/commonUtility/getVessel').success(function(datas) {
			$scope.vesselList = datas;
		}).error(function(datas) {
		});

		$http.get('app/commonUtility/getPortISoCodeList').success(function(data) {
			$scope.podisoList = data;
		}).error(function(datas) {
		});

		$http.get('app/oneOffDirect/getPortISoCodeList').success(function(data) {
			$scope.polisoList = data.portIsoList;
		}).error(function(datas) {
		});

		/*
		 * $http.get('app/commonUtility/getPortISoCodeList').success(function(data) {
		 * $scope.podisoList = data; }).error(function(datas) { });
		 */

	};

	/*
	 * $scope.$watch('oneOff.vessel', function(newValue, oldValue) {
	 * $scope.oneOff.voyage = '' $scope.voyageList = []; if (newValue != '') {
	 * $scope.onChangeVessel($scope.oneOff.vessel); } });
	 */

	$scope.$watch('oneOff.vessel', function(newValue, oldValue) {
		if (newValue != '' && newValue != undefined) {
			$http.get('app/commonUtility/voyageList?vesselCode=' + newValue).success(function(datas) {
				// $scope.voyageList=[];
				$scope.voyageList = datas;
				// $scope.quotation.voyage='';
			}).error(function(data) {

			});
		} else {
			$scope.voyageList = [];
			$scope.oneOff.voyage = '';
		}

	});
	
	$scope.$watch('oneOff.voyage', function(newValue, oldValue) {
		if (newValue != '' && newValue != undefined) {
		var url = 'app/finalloadingsummary/fetchingActivityService?voyageCode='+ newValue
				$http.post(url).success(function(result) {
				if (result) {
                $scope.oneOff.service =result.objflsBean.service;
                $scope.oneOff.activity =result.objflsBean.activity;
            }
			}).error(function(data) {

			});
			}

	});

	$scope.$watch('oneOff.poliso', function(newValue, oldValue) {
		if (newValue != '' && newValue != undefined) {
			$http.get('app/oneOffDirect/getPortByISO?portIso=' + newValue).success(function(datas) {
				// $scope.voyageList=[];
				$scope.polList = datas.portList;
				// $scope.quotation.voyage='';
			}).error(function(data) {

			});
		} else {
			$scope.polList = [];
			// $scope.oneOff.pol = '';
		}
	});

	$scope.$watch('oneOff.podiso', function(newValue, oldValue) {
		if (newValue != '' && newValue != undefined) {
			$http.get('app/oneOffDirect/getPortByISO?portIso=' + newValue).success(function(datas) {
				// $scope.voyageList=[];
				$scope.podList = datas.portList;
				// $scope.quotation.voyage='';
			}).error(function(data) {

			});
		} else {
			$scope.podList = [];
			// $scope.oneOff.pod = '';
		}
	});

	$scope.$watch('oneOff.customerName', function(newValue, oldValue) {

		if (newValue != '' && newValue != undefined) {

			$http.post('app/oneOffDirect/getCustCatgo', newValue).success(function(datas) {

				$scope.customerData = datas;
				$scope.oneOff.custCategory = $scope.customerData[0].custCategory;

			}).error(function(datas) {
				logger.logError("Error Please Try Again");
			});

		}

	});

	$scope.$watchCollection('[oneOff.pol,oneOff.voyage]', function(newValue, oldValue) {

		if (newValue != '' && newValue != undefined) {
			$http.get('app/oneOffDirect/getSailingDate?pol=' + $scope.oneOff.pol + '&voyage=' + $scope.oneOff.voyage).success(function(datas) {
				$scope.oneOff.sailingDate = datas.sailingDate;
			}).error(function(data) {
			});
		}

	});

	$scope.getDropdownvalue();

	/**
	 * load Detail Table
	 */

	$scope.loadCrTable = function() {
		var crtablerow1 = {};

		crtablerow1 = {
			rateType: 'JV Pool in Rate',
			slotRate: 0,
			ewri: 0,
			baf: 0,
			 conttypevalue:0,
			total: 0
		};
		$scope.oneOff.oneOffDetail.push(crtablerow1);

		crtablerow1 = {
			rateType: 'Current Rate On File',
			slotRate: 0,
			ewri: 0,
			baf: 0,
			 conttypevalue:0,
			total: 0
		};
		$scope.oneOff.oneOffDetail.push(crtablerow1);

		crtablerow1 = {
			rateType: 'Last One Off Rate',
			slotRate: 0,
			ewri: 0,
			baf: 0,
			 conttypevalue:0,
			total: 0
		};
		$scope.oneOff.oneOffDetail.push(crtablerow1);

		crtablerow1 = {
			rateType: 'Requested Rate(One Off)',
			slotRate: 0,
			ewri: 0,
			baf: 0,
			 conttypevalue:0,
			total: 0
		};
		$scope.oneOff.oneOffDetail.push(crtablerow1);

		crtablerow1 = {
			rateType: 'Rate to be Offered',
			slotRate: 0,
			ewri: 0,
			baf: 0,
			 conttypevalue:0,
			total: 0
		};
		$scope.oneOff.oneOffDetail.push(crtablerow1);
	}

	$scope.loadCrTable();


	var idx = $scope.oneOff.oneOffDetail.findIndex(function(obj) { return obj.rateType == 'Rate to be Offered' });
	var x = idx;
	var i = 1;
	


	$scope.loadSubList = function(index, oneOffDetail) {

		if (i < 8) {
			var idxOf = oneOffDetail.findIndex(function(obj) { return obj.rateType == 'Rate to be Offered' });
			if (idxOf == idx) {

				if (oneOffDetail[idx].rateType != 'Rate to be Offered') {
					i = oneOffDetail[x].rateType.charAt(8);
					i++;
					index = x + 1;
					var obj = {

						rateType: 'Request ' + [i] + '- Requested Rate(One Off) ',
						slotRate: 0,
						ewri: 0,
						baf: 0,
						 conttypevalue:0,
						total: 0,
						copy: true,
						original: false,
					}

					$scope.oneOff.oneOffDetail.copy = true;
					$scope.oneOff.oneOffDetail.original = true;
					$scope.oneOff.oneOffDetail.splice(index, 0, obj);
					x++;

				} else {
					var obj = {

						rateType: 'Request ' + [i] + '- Requested Rate(One Off) ',
						slotRate: 0,
						ewri: 0,
						baf: 0,
						 conttypevalue:0,
						total: 0,
						copy: true,
						original: false,
					}
					index++;

					$scope.oneOff.oneOffDetail.copy = true;
					$scope.oneOff.oneOffDetail.original = true;
					$scope.oneOff.oneOffDetail.splice(index, 0, obj);
				}
			} else {
				x = idxOf - 1;
				i = oneOffDetail[x].rateType.charAt(8);
				i++;
				index = x + 1;
				var obj = {

					rateType: 'Request ' + [i] + '- Requested Rate(One Off) ',
					slotRate: 0,
					ewri: 0,
					baf: 0,
					 conttypevalue:0,
					total: 0,
					copy: true,
					original: false,
				}

				$scope.oneOff.oneOffDetail.copy = true;
				$scope.oneOff.oneOffDetail.original = true;
				$scope.oneOff.oneOffDetail.splice(index, 0, obj);
				x++;

			}


		} else {
			logger.logError("Requested Additional Rows are allowed only upto 8 Rows");
		}
	}



	var j = 1;

	$scope.loadSubList1 = function(index, oneOffDetail) {

		var idxn = oneOffDetail.length;
		var y = idxn - 1;

		if (j < 8) {
			if (oneOffDetail[y].rateType != 'Rate to be Offered') {
				j = oneOffDetail[y].rateType.charAt(8);
				j++;
				index = y + 1;
				var obj = {

					rateType: 'Request ' + [j] + '- Rate to be Offered ',
					slotRate: 0,
					ewri: 0,
					baf: 0,
					 conttypevalue:0,
					total: 0,
					copy: true,
					original: false,
				}

				$scope.oneOff.oneOffDetail.copy = true;
				$scope.oneOff.oneOffDetail.original = true;
				$scope.oneOff.oneOffDetail.splice(index, 0, obj);

			} else {
				var obj = {

					rateType: 'Request ' + [j] + '- Rate to be Offered ',
					slotRate: 0,
					ewri: 0,
					baf: 0,
					 conttypevalue:0,
					total: 0,
					copy: true,
					original: false,
				}
				index++;

				$scope.oneOff.oneOffDetail.copy = true;
				$scope.oneOff.oneOffDetail.original = true;
				$scope.oneOff.oneOffDetail.splice(index, 0, obj);
			}
			y++;

		} else {
			logger.logError("Requested Additional Rows are allowed only upto 8 Rows");
		}

	}



	$scope.cancel = function() {
		$location.path("/oneoffdirectrate/list");
	};

	if ($scope.odrId == undefined) {
		var customerName = $scope.oneOff.customerName;
		var custCategory = $scope.oneOff.custCategory;
		var poliso = $scope.oneOff.poliso;
		var podiso = $scope.oneOff.podiso;
		var pol = $scope.oneOff.pol;
		var pod = $scope.oneOff.pod;
		var conType = $scope.oneOff.conType;
		var vessel = $scope.oneOff.vessel;
		var voyage = $scope.oneOff.voyage;
		var sailingDate = $scope.oneOff.sailingDate;
		var vTues = $scope.oneOff.vTues;
		var type = $scope.oneOff.type;
		var type2 = $scope.oneOff.type2;
		var shipment = $scope.oneOff.shipment;
		var utilization = $scope.oneOff.utilization;
		var ladenType = $scope.oneOff.ladenType;
		var files = $scope.oneOff.files;
		$scope.edit = false;

	} else {
		$http.post('app/oneOffDirect/edit', $scope.odrId).success(function(result) {

			if (result.edit == false) {
				logger.logError("Please Try Again");
			} else {
				$scope.edit = true;
				$scope.oneOff = angular.copy(result);
				$scope.oneOff.customerName = angular.copy(result.customerName);
				$scope.oneOff.oneOffDetail = angular.copy(result.lOneOffBean);
				$scope.oneOff.fileList = angular.copy(result.files);
				$scope.oneOff.files = angular.copy(result.files);
				$scope.oneOff.status="S";
				$timeout(function(){ 
				    $scope.oneOff.sailingDate = angular.copy(result.sailingDate.toString());
				},200);
			}
		}).error(function(data) {
			console.log("data" + data);
		});
	}




	$scope.update = function(oneOffDirectForm, oneOff) {
		if (new validationService().checkFormValidity($scope.oneOffDirectForm)) {
			$scope.oneOff.odrId = $scope.odrId;
			var updateData = $scope.oneOff;

			var myURL = 'app/oneOffDirect/update';
			$http({
				url: myURL,
				data: updateData,
				method: 'post',
				dataType: 'json',
				headers: {
					'Accept': 'application/json',
					'Content-Type': 'application/json'
				}
			}).success(function(data) {

				if (data.success == true) {
					if ($scope.files.length > 0) {
						for (var i = 0; i < $scope.files.length; i++) {
							angular.forEach($scope.files[i], function(files, index) {
								var frmData = new FormData();
								// files.append("filename", data.)
								frmData.append("file", files);
								frmData.append("odrId", data.odrId);
								$.ajax({
									type: "POST",
									url: "app/oneOffDirect/saveuploadfile",
									data: frmData,
									contentType: false,
									processData: false,
									success: function(result) {
									}
								});
							});
						}

					}

					logger.logSuccess(" Updated Successfully");
					$location.path("/oneoffdirectrate/list");

				} else {
					logger.logSuccess("Not Updated!");
				}
			}).error(function(data) {
				logger.logSuccess("Error!");
			});
		}

		else {
			toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.oneOffDirectForm.$validationSummary), 555000, 'trustedHtml');
		}

	};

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
	if (dropZone) {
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
//		debugger;
		total_bytes_uploaded = 0;   //reset total bytes counting
		if (dropzone == true) {
			var dropbox_files = evt.dataTransfer.files; //evt.dataTransfer.files not available inside reader.onload, so store this here.
		}
		// Reset progress indicator on new file selection.
		progress.style.width = '0%';
		progress.textContent = '0%';
		reader = new FileReader();
		reader.onerror = errorHandler;
		reader.onprogress = updateProgress;
		reader.onabort = function(e) {
			alert('File read cancelled');
		};
		reader.onloadstart = function(e) {
			document.getElementById('progress_bar').className = 'loading';
		};
		reader.onload = function(e) {
			// Ensure that the progress bar displays 100% at the end.
			progress.style.width = '100%';
			progress.textContent = '100%';
			setTimeout("document.getElementById('progress_bar').className='';", 2000);

			//fill result file-list for 3-rd example
			//___BEGIN___
			var files = (dropzone == true) ? dropbox_files : evt.target.files; // FileList object

			// files is a FileList of File objects. List some properties.
			var output = [];
			for (var i = 0, f; f = files[i]; i++) {
				total_bytes_uploaded = total_bytes_uploaded + f.size;
				output.push('<li><strong>', escape(f.name), '</strong> (', f.type || 'n/a', ') - ',
					f.size, ' bytes, last modified: ',
					f.lastModifiedDate ? f.lastModifiedDate.toLocaleDateString() : 'n/a',
					'</li>');
			}
//			debugger;
			if (files.length > 0) {
				$scope.files.push(files);
			}

			//filelist generated...

			if (total_bytes_uploaded > limit_size) {
				//add oversize notification...
				output.push('<li><strong><font color="red">total_size (', total_bytes_uploaded, ' bytes) > limit_size (', limit_size, ' bytes)</font></string></li>');
			}
			document.getElementById('file_list3').innerHTML = '<ul>' + output.join('') + '</ul>';
			//___END___
		};

		// Read in the file as a binary string.
		if (dropzone != true && typeof evt.target.files[0] == 'undefined') { }//if not dropzone, but no any files, maybe selected empty file... Do nothing in this case...
		else {//else, try to read
			reader.readAsBinaryString(
				(dropzone == true)                    //if files uploaded using dropzone
					? evt.dataTransfer.files[0]   //read this
					: evt.target.files[0]         //if by selecting files - read this.
			);
		}
	}

	//    document.getElementById('files1').addEventListener('change', handleFileSelect3, false);
	var dropZone1 = document.getElementById('files1');
	if (dropZone1) {
		addEventListener('change', handleFileSelect3, false);
	}


});








