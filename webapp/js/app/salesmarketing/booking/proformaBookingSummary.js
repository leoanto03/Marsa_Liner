'use strict';
app.controller('bookingsummarySearchCtrl', function(sharedProperties, $scope, $rootScope, $http, $location, $state, logger, $log, ngDialog, $modal, utilsService, $window, $filter, $controller, $timeout) {
   
    
    
    $scope.vesselList = [];
    $scope.sectorList = [];
    $scope.allocationList = [];
    $scope.utilizedList = [];
    $scope.slotList = [];
    $scope.polList = [];
    $scope.podList = [];
    $scope.stackList = [];
    $scope.customerList = [];
    $scope.validated = false;
    $scope.summaryReportList = [];
    $scope.messageHeaderList = [];
    $scope.grandReportList = [];
    $scope.slotheader = [];
    $scope.slotReportList = [];
    $scope.commonList = [];
    $scope.vesselcapacity = 0;
    $scope.ssfUtil = 0;
    $scope.robList = [];
    $scope.isRobView = false;     
    $scope.bookingSummary = {
        polwithSeq : '',
        podwithSeq : '',
        slot : '',
        slotshortName : '',
        vesselName : '',
        vesselId : '',
        voyageNo : '',
        sectorId : '',
        sectorName : '',
        stack : '',
		mlo : '',
        polMultiSelectList : [],
        podMultiSelectList : []
    };

    //for allocation tues
    $scope.vesselcapacity = 0;
    $scope.slotallocteus = 0;
    $scope.slotallocweight = 0;
    $scope.slotallocpercentage = 0;
    $scope.slotweightpercentage = 0;
    $scope.slotutilteus = 0;
    $scope.slotutilweight = 0;
    $scope.slotutilpercentage = 0;
    var ssfteus = 0;
    var ssfUtil = 0;
    var ssfutilweight = 0;
    var ssfutilpercentage = 0;
    $scope.totals = 0;
    $scope.priorityList = [];
    //Added for SSF    
    $scope.ssfallocteus = 0;
    $scope.ssfallocweight = 0;
    $scope.ssfallocpercentage = 0;
    $scope.ssfutilteus = 0;
    $scope.ssfutilweight = 0;
    $scope.ssfutilpercentage = 0;
    $scope.totalallocation = 0;
    $scope.totalutilized = 0;

    var bookObj = {
        email : '',
        filename : ''
    };
    $scope.book = angular.copy(bookObj);

    $scope.selectall = true;
    $scope.selectAll = function(value) {
        for ( var index in $scope.messageHeaderList) {
            console.log($scope.messageHeaderList[index])
            var colum = $scope.messageHeaderList[index];
            if (colum.isDefault == false) {
                if (value == true) {
                    colum.visible = true;
                } else {
                    colum.visible = false;
                }
            }
        }

    }

    $("#pol").multiselect({
        maxHeight : 200,
        includeSelectAllOption : true,
        disableIfEmpty : true,
    });

    $("#pod").multiselect({
        maxHeight : 200,
        includeSelectAllOption : true,
        disableIfEmpty : true,
    });
    $("#multiselect-button").addClass("width_100 input-sm line-height-5");

    $scope.totContainerHdr = [ "20's", "40's", "Total Teus" ];
    $scope.getDropdownvalue = function() {

        $http.get('proformabooking/summary/slot').success(function(datas) {
            $scope.slotList = datas.slotList;
        });

        $http.get('proformabooking/summary/stack').success(function(datas) {
            $scope.stackList = datas.stackList;
        });

        $http.get('proformabooking/summary/vessel?formCode=' + $('#form_code_id').val()).success(function(data) {
            $scope.vesselList = data.vesselList;
            $scope.messageHeaderList = data.polPodSummaryHeaderList;
        });
		$http.get('app/commonUtility/getCustomerList').success(function(datas) {
	        $scope.customerList = datas;
    	}).error(function(datas) {
        	$scope.customerList = [];
    	});
    };
    $scope.$watch('bookingSummary.vesselId', function(newValue, oldValue) {
        $scope.bookingSummary.voyageNo = '';
        $scope.bookingSummary.sectorId = '';
        $scope.voyageList = [];
        if (newValue != '') {
            $scope.onChangeVessel($scope.bookingSummary.vesselId);

        }
    });
    $scope.getDropdownvalue();

    $scope.onChangeVessel = function(vesselId) {
        $http.get('app/commonUtility/voyageList?vesselCode='+vesselId).success(function(data) {

            $scope.voyageList = data;
            $scope.robList = [];
            $scope.isRobView = false;

        });
    };

    $scope.$watch('bookingSummary.voyageNo', function(newValue, oldValue) {
        $scope.bookingSummary.sectorId = '';
        $scope.sectorList = [];
        $scope.portList = [];
        if (newValue != '') {
            $scope.onChangeVoyage($scope.bookingSummary.voyageNo);
            $scope.FetchPort($scope.bookingSummary.voyageNo);
            $scope.getRobList();
        }
    });
    $scope.$watch('bookingSummary.polwithSeq', function(newValue, oldValue) {
        $scope.getRobList();
    })
    $scope.$watch('bookingSummary.podwithSeq', function(newValue, oldValue) {
        $scope.getRobList();
    })
    $scope.getRobList = function() {
        $scope.robList = [];
        var obj = {
            voyageNo : $scope.bookingSummary.voyageNo,
            pol : $scope.bookingSummary.polwithSeq,
            pod : $scope.bookingSummary.podwithSeq
        };
        $http.post('booking/request/robList', obj).success(function(data) {
            console.log(data)
            if (data.bookingRequest.length == 0) {
                $scope.isRobView = false;
            }

            $scope.robList = data.bookingRequest;
        }).error(function(data) {
        });
    }
    $scope.viewRob = function() {
        if ($scope.robList.length > 0) {
            $scope.isRobView = true;
        } else {
            $scope.isRobView = false;
        }
    }

    $scope.onChangeVoyage = function(voyageNo) {
        $http.post('proformabooking/summary/service', voyageNo).success(function(data) {
            $scope.sectorList = data;
            $scope.bookingSummary.sectorId = data[0].sectorId;
            $scope.FetchPort(voyageNo);

        }).error(function(data) {
        });
    };

    $scope.utilizedTues = function(bookingSummary) {
        $http.post('proformabooking/summary/getUtilizedTeus', bookingSummary).success(function(data) {
            if (data.utilizedList != null)
                $scope.utilizedList = data.utilizedList;
        }).error(function(data) {
        });

    }
    //get allocated tues
    $scope.getAllocationTues = function(vesselId, sectorId) {
        var dataObject = {
            vesselId : vesselId,
            sectorId : sectorId
        };

        $http.get('booking/request/vesselcapacity?vessel=' + vesselId + '&sector=' + sectorId).success(function(datas) {
            $scope.vesselcapacity = datas;
            $scope.totalallocation = $scope.vesselcapacity;

            $http.post('proformabooking/summary/getAllocationTeus', dataObject).success(function(data) {
                if (data.allocationList != null)
                    $scope.allocationList = data.allocationList;
                $scope.iterate();
            }).error(function(datas) {
            });
        }).error(function(data) {
        });
    }

    $scope.iterate = function() {

        angular.forEach($scope.allocationList, function(value, key) {
            console.log("value")
            console.log(value)
            var aSlot = value.slotName;
            $scope.allocationList[key].utilizedTues = 0;
            $scope.allocationList.ssfUtil = '';
            $scope.allocationList[key].utilizedWeight = 0;
            $scope.allocationList[key].slotutilpercentage = 0;
            $scope.allocationList[key].slotweightpercentage = 0;

            angular.forEach($scope.utilizedList, function(uvalue, ukey) {
                var uSlot = uvalue.slot;
                var uTeus = parseInt(uvalue.utilizedTues);
                var uWeight = parseInt(uvalue.utilizedWeight);
                if (aSlot == uSlot) {

                    $scope.allocationList[key].utilizedTues += uTeus;
                    $scope.allocationList[key].utilizedWeight += uWeight;
                    console.log("util total for each slot");
                    console.log(uSlot);
                    console.log($scope.allocationList[key].utilizedTues);

                    //total percentage
                    var totalPercentage = (value.utilizedTues / value.slotallocteus) * 100;
                    var newnumber = totalPercentage.toFixed(parseInt(2));
                    if (newnumber != 0 && newnumber != 'NaN') {
                        $scope.allocationList[key].slotutilpercentage = newnumber + '%';
                    } else {
                        $scope.allocationList[key].slotutilpercentage = 0;
                    }

                    //weight percentage
                    var totalweightPercentage = (value.utilizedWeight / value.slotallocweight) * 100;
                    var newnumber = totalweightPercentage.toFixed(parseInt(2));
                    if (newnumber != 0 && newnumber != 'NaN') {

                        $scope.allocationList[key].slotweightpercentage = newnumber + '%';
                    } else {
                        $scope.allocationList[key].slotweightpercentage = 0;
                    }
                    //
                } else {

                }

            });
            //  angular.forEach($scope.utilizedList, function(value, key) {

            //   });
        });

    }

    //Get Pol dropDown 
    $scope.FetchPort = function(voyageNo) {
        $http.post('proformabooking/summary/pol', voyageNo).success(function(data) {
            $scope.hansonpol = [];
            angular.forEach(data.polList, function(value, key) {
                $scope.hansonpol.push(value.id);
            });
            $scope.polList = angular.copy($scope.hansonpol);
            console.log("$scope.polList");
            console.log($scope.polList)

            $timeout(function() {
                $('#pol').multiselect('deselectAll', false);
                $('#pol').multiselect('updateButtonText');
                $("#pol").multiselect('rebuild');
            }, 2, false);

        });

        $http.post('proformabooking/summary/pod', voyageNo).success(function(data) {
            $scope.hansonpod = [];
            angular.forEach(data.podList, function(value, key) {
                $scope.hansonpod.push(value.id);
            });
            $scope.podList = angular.copy($scope.hansonpod);
            $timeout(function() {
                $('#pod').multiselect('deselectAll', false);
                $('#pod').multiselect('updateButtonText');
                $("#pod").multiselect('rebuild');
            }, 2, false);

        });

    };

    $scope.getbookingSummaryReport = function(bookingSummaryForm, bookingSummary) {
	if ($scope.bookingSummary.vesselId != null && $scope.bookingSummary.vesselId != undefined && $scope.bookingSummary.vesselId != '' && 
		$scope.bookingSummary.voyageNo != null && $scope.bookingSummary.voyageNo != undefined && $scope.bookingSummary.voyageNo != '' && 
		$scope.bookingSummary.polMultiSelectList != null && $scope.bookingSummary.polMultiSelectList != undefined && $scope.bookingSummary.polMultiSelectList != '' && 
		$scope.bookingSummary.podMultiSelectList != null && $scope.bookingSummary.podMultiSelectList != undefined && $scope.bookingSummary.podMultiSelectList != '') {
        $scope.summaryReportList = [];
        $scope.grandReportList = [];
        $scope.slotheader = [];
        $scope.slotReportList = [];
        $('#search').attr('disabled', true);
		$http.post('proformabooking/summary/getReport', $scope.bookingSummary).success(function(data) {
            if (data.success == true) {
                $scope.summaryReportList = data.lBookingSummary;                
                console.log("list")
                console.log($scope.summaryReportList)
                $scope.grandReportList = data.grandReportList;
                $scope.slotheader = $scope.grandReportList.slotSet;
                $scope.slotReportList = $scope.grandReportList.resultList;
                console.log("slotReportList");
                var polList = angular.copy($scope.slotReportList);
                console.log(polList);
                $scope.slotReportList.sort(function(a, b) {
                    var nameA = a.POL.toLowerCase(), nameB = b.POL.toLowerCase()
                    if (nameA < nameB) //sort string ascending
                        return -1
                    if (nameA > nameB)
                        return 1
                    return 0 //default return value (no sorting)
                });
                console.log($scope.slotReportList);
                $scope.getAllocationTues($scope.bookingSummary.vesselId, $scope.bookingSummary.sectorId);
                $scope.utilizedTues($scope.bookingSummary);
        		$('#search').attr('disabled', false);
            } else {
                $scope.summaryReportList = [];
                //$scope.messageHeaderList =  [];
                $scope.grandReportList = [];
                $scope.slotheader = [];
                $scope.slotReportList = [];

                if ($scope.dataLoopCount == 0) {
                    $scope.showEmptyLabel = true;
                }
                logger.logError("Error Please Try Again");
        		$('#search').attr('disabled', false);
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
	} else {
            logger.logError("Please select the mandatory fields.");
	}
    };
    
    
	$scope.getexcelPending = function(bookingSummaryForm, bookingSummary) {
		if ($scope.bookingSummary.mlo != null && $scope.bookingSummary.mlo != undefined && $scope.bookingSummary.mlo != '') {
			$http.post("proformabooking/summary/generateExcelPending", $scope.bookingSummary).success(function(response) {
				$('#exportPendingXL').append('<a id="tbExcelExport" stype="display:none" href="filePath/PendingProformaInvReqSummary.xlsx" download="PendingProformaInvReqSummary.xlsx"></a>');
				$("#tbExcelExport").bind('click', function() {
				});
				$('#tbExcelExport').simulateClick('click');

			}).error(function(result) {
				logger.logError("Error Please Try Again");
			});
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

		} else {
			logger.logError("Please select the Customer to download excel.");
		}
	};

    $scope.selectedVisibility = [];
    $scope.getSelectedColumn = function(index) {

        var value = $scope.messageHeaderList.indexOf(index);
        var indexExsists = $scope.selectedVisibility.indexOf(index);
        if (indexExsists == -1) {
            $scope.selectedVisibility.push(value);
        }
    };

    $scope.onDropComplete = function(index, obj, evt) {
        var otherIndex = $scope.messageHeaderList.indexOf(obj);

        if (index != undefined) {
            $scope.messageHeaderList.splice(otherIndex, 1);
            $scope.messageHeaderList.splice(index, 0, obj);
        }

        else if (index = "undefined") {
            $scope.messageHeaderList.splice(otherIndex, 1);
            $scope.messageHeaderList.splice($scope.messageHeaderList.length, 0, obj);
        }
    };

    $scope.resetBookingSummary = function() {
        $scope.bookingSummary = {
            pol : '',
            pod : '',
            slot : '',
            slotshortName : '',
            vesselName : '',
            vesselId : '',
            voyageNo : '',
            sectorId : '',
            sectorName : '',
            stack : ''
        };
        $scope.summaryReportList = [];
        $scope.grandReportList = [];
        $scope.slotheader = [];
        $scope.slotReportList = [];
    };

    //excel export 
    $scope.excel = function(bookingSummary, summaryReportList, messageHeaderList) {

        var groupHeaderSelectedList = $filter('filter')($scope.messageHeaderList, {
            visible : true
        }, true);
        var objWholeData = {
            'headerDetails' : bookingSummary,
            'lBookingSummary' : summaryReportList,
            'slotSet' : $scope.slotheader,
            'resultList' : $scope.slotReportList,
            'polPodSummaryHeaderList' : groupHeaderSelectedList,
        };

        console.log(objWholeData)

        $http.post("proformabooking/summary/generateExcel",objWholeData).success(function(response) {
                
                   $('#exportXl').append('<a id="tbExcelExport" stype="display:none" href="filePath/ProformaInvReqSummary.xlsx" download="ProformaInvReqSummary.xlsx"></a>');
                   $("#tbExcelExport").bind('click', function() {
                   });
                   $('#tbExcelExport').simulateClick('click');

            }).error(function(result) {
                logger.logError("Error Please Try Again");
            });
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

    }
    $scope.draftexcel = function(bookingSummary) {
        var groupHeaderSelectedList = $filter('filter')($scope.messageHeaderList, {
            visible : true
        }, true);
        var objWholeData = {
            'headerDetails' : bookingSummary,
            'polPodSummaryHeaderList' : groupHeaderSelectedList,
        };

        $http.post("proformabooking/summary/draftExcel", objWholeData).success(function(response) {
            if(response.success){
                $('#draftexportXl').append('<a id="tbdraftExcelExport" stype="display:none" href="filePath/DraftBookingSummary.xlsx" download="DraftBookingSummary.xlsx"></a>');
                $("#tbdraftExcelExport").bind('click', function() {
                });
                $('#tbdraftExcelExport').simulateClick('click');
            }else{
                logger.log("No Records Found")
            }
            

        }).error(function(result) {
            logger.logError("Error Please Try Again");
        });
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

    }

    // Send Email
    $scope.sendEmail = function(bookingSummary, summaryReportList, messageHeaderList) {
        if ($scope.book.filename.length > 0) {
            var groupHeaderSelectedList = $filter('filter')($scope.messageHeaderList, {
                visible : true
            }, true);
            var objWholeData = {
                'headerDetails' : bookingSummary,
                'lBookingSummary' : summaryReportList,
                'slotSet' : $scope.slotheader,
                'resultList' : $scope.slotReportList,
                'polPodSummaryHeaderList' : groupHeaderSelectedList,
                'filename' : $scope.book.filename,
                'email' : $scope.book.email
            };

            console.log("whole data");
            console.log(objWholeData);

            $http.post("proformabooking/summary/sendEmailProforma", objWholeData).success(function(response) {
                if (response.success) {
                    $scope.book = angular.copy(bookObj);
                }
            }).error(function(result) {
                logger.logError("Error Please Try Again");
            });
        } else {
            $scope.errObj = {
                'FileName' : "Please enter a fileName"
            };
            logger.logError('Please correct the errors' + logger.getErrorHtml($scope.errObj));
        }
    }

    $scope.helpVideo = function() {
        ngDialog.close();
        ngDialog.open({
            template : 'bookingSummaryHelpModal',
            scope : $scope,
            controller : $controller('bookingSummaryHelpCtrl', {
                $scope : $scope
            })
        });
    };
    
   
    
    $scope.sendRequest = function(bookingSummary) {
            
        // ngDialog.close();
        ngDialog.open({
            template : 'proformaInvoiceRequest',
            scope : $scope,
            controller : $controller('proformaInvoiceReqCtrl', {
                $scope : $scope,
                data : {
                    "bookDtlId" : bookingSummary.bookDtlId,
                    "bookingBean" : bookingSummary
                }
            /* selectedDropDown:selection */
            })
        });
       
    };
    
    $scope.cancelRequest = function(bookingSummary) {
        
        // ngDialog.close();
        ngDialog.open({
            template : 'proformaInvoiceCancel',
            scope : $scope,
            controller : $controller('proformaInvoiceReqCancelCtrl', {
                $scope : $scope,
                data : {
                    "bookDtlId" : bookingSummary.bookDtlId
                }
            /* selectedDropDown:selection */
            })
        });
    };    
    
    
    $scope.fileUpload = function(rowObject) {
        var isOpenModal = true;
        $scope.tempRowObject = rowObject;
        if (isOpenModal) {
            ngDialog.close();
            ngDialog.open({
                template : 'bookiFileUpload',
                scope : $scope
            });
        }

    }
    
    $rootScope.uploadFile = function(element) {
        $scope.excelfile = element.files[0];
        console.log($scope.excelfile);
    }
    
    $rootScope.uploadBookFile = function() {
        ngDialog.close();
        var excelfile = $scope.excelfile;
        if(excelfile!=undefined && excelfile!=null){
        var fileExtension = excelfile.name;
        var fName = [];
        fName = fileExtension.split(".");
        for (var i = 0; i < fName.length; i++) {
//            if (fName[i] == "xls" || fName[i] == "xlsx") {
                var frmData = new FormData();
                frmData.append("file", excelfile);
                frmData.append("bookDtlId",$scope.tempRowObject.bookDtlId);  
                $.ajax({
                    type : "POST",
                    url : "proformabooking/summary/uploadfile",
                    data : frmData,
                    contentType : false,
                    processData : false,
                    success : function(result) {
                        if (result.success) {
                            $scope.tempRowObject.docFile = result.headerDetails.docFile;
                            logger.logSuccess('Uploaded Sucessfully!');
                        } else {
                            logger.logError('Unable to upload');
                        }

                    }

                });
//            }

        }
        }else{
            logger.logError('File not valid!');
        }
    }
    
  //Download

    $scope.fileDownload = function(rowData,index) {
        $("#fileExport"+index).bind('click', function() {
            console.log($(this).attr('href'));
        });
        $("#fileExport"+index).simulateClick('click');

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

app.controller('proformaInvoiceReqCtrl', function($scope, $location, $http, ngDialog, logger, data) {
    
	$scope.hideCheck = false;
	$scope.SendConfirm = function() {

		var bookId = data.bookDtlId;
		$http.get('proformabooking/summary/sendProformaInvoiceRequest?bookDtlId=' + bookId).success(function(data) {
			if (data.success == true) {
				logger.logSuccess("Proforma Invoice Requested Successfully!");
			
				$scope.summaryReportList = $scope.summaryReportList.filter(function(obj) {

					if (obj.bookDtlId == bookId) {
						obj.status = 'Pending';
					}
					return obj;
				});
				if (data.message != null && data.message != '') {
					if (data.message == 'Mail has been sent!') {
						logger.logSuccess("Mail has been sent!");
					} else if (data.message == 'Erro in mail sending.') {
						logger.logError("Erro in mail sending.");
					}
				}

				ngDialog.close();
			} else {
				logger.logError("Not Requested!");
				ngDialog.close();
			}
		}).error(function(data) {
			console.log("data" + data);
		});

		//$location.path("/booking/proformabookingsummary/search");

	}

	$scope.SendConfirmBoth = function() {

		var bookId = data.bookDtlId;
		$scope.bookingFullDetails = data.bookingBean;

		$http.get('proformabooking/summary/sendProformaInvoiceRequest?bookDtlId=' + bookId).success(function(data) {
			if (data.success == true) {
				logger.logSuccess("Proforma Invoice Requested Successfully!");
                		$scope.hideCheck = true;
                	
				$scope.summaryReportList = $scope.summaryReportList.filter(function(obj) {

					if (obj.bookDtlId == bookId) {
						obj.status = 'Pending';
					}
					return obj;
				});

    $scope.getinvoiceGenerateData = {
        vesselCode : '',
        voyageId : '',
        pol : '',
        pod : '',
        slot : '',
        customer : '',
        company_code : '',

    };
			
    $scope.getinvoiceGenerateData.vesselCode = $scope.bookingFullDetails.vesselId;
    $scope.getinvoiceGenerateData.voyageId = $scope.bookingFullDetails.voyageNo;
    $scope.getinvoiceGenerateData.pol = $scope.bookingFullDetails.pol;
    $scope.getinvoiceGenerateData.pod = $scope.bookingFullDetails.pod;
    $scope.getinvoiceGenerateData.slot = $scope.bookingFullDetails.slot;
    $scope.getinvoiceGenerateData.customer = $scope.bookingFullDetails.mlo;
	$scope.getinvoiceGenerateData.bookDtlId = $scope.bookingFullDetails.bookDtlId;

        var url = 'proformabooking/summary/ViewList';
        var viewData = $scope.getinvoiceGenerateData;
        $http.post(url, viewData).success(function(data) {
	    $scope.sendList = [];
            console.log(viewData);
            console.log(data.lInvoiceGenarateShowList);            
			if (data.lInvoiceGenarateShowList != null && data.lInvoiceGenarateShowList != '' && data.lInvoiceGenarateShowList != undefined) {
				if (data.lInvoiceGenarateShowList.length > 1){
	            	logger.logError("Multiple Quotation available, hence Proforma Invoice not generated.");
	            	$scope.hideCheck = false;
				} else if (data.lInvoiceGenarateShowList.length == 1) {
					for ( var i = 0; i < data.lInvoiceGenarateShowList.length; i++) {
                		var invoiceGenerateData = {};
                		invoiceGenerateData.submitVesselName = $scope.getinvoiceGenerateData.vesselCode;
                		invoiceGenerateData.submitVoyageId = $scope.getinvoiceGenerateData.voyageId;
                		invoiceGenerateData.companyCode = data.lInvoiceGenarateShowList[i].company;
                		invoiceGenerateData.taxStatus = data.lInvoiceGenarateShowList[i].taxStatus;
                		invoiceGenerateData.submitShortMlo = data.lInvoiceGenarateShowList[i].submitShortMlo;
                		invoiceGenerateData.submitMlo = data.lInvoiceGenarateShowList[i].submitMlo;
                		invoiceGenerateData.submitPayer = data.lInvoiceGenarateShowList[i].submitPayer;
                		invoiceGenerateData.submitShortPayer = data.lInvoiceGenarateShowList[i].submitShortPayer;
                		invoiceGenerateData.submitPol = data.lInvoiceGenarateShowList[i].submitPol;
                		invoiceGenerateData.submitPod = data.lInvoiceGenarateShowList[i].submitPod;
                		invoiceGenerateData.submitSlot = data.lInvoiceGenarateShowList[i].submitSlot;
                		invoiceGenerateData.submitShortSlot = data.lInvoiceGenarateShowList[i].submitShortSlot;
                		invoiceGenerateData.submitBlno = data.lInvoiceGenarateShowList[i].submitBlno;
                		invoiceGenerateData.submithidBlno = data.lInvoiceGenarateShowList[i].submitHidBlno;
                		invoiceGenerateData.quotationNo = data.lInvoiceGenarateShowList[i].submitQuotationNo;
                		invoiceGenerateData.sailingDate = data.lInvoiceGenarateShowList[i].submitSailingDate;
                		invoiceGenerateData.currency = data.lInvoiceGenarateShowList[i].submitCurrency;
                		invoiceGenerateData.exRate = data.lInvoiceGenarateShowList[i].submitex_rate;
                        invoiceGenerateData.quoteCurrency = data.lInvoiceGenarateShowList[i].quoteCurrency;
                        invoiceGenerateData.quoteCurrencyExRate = data.lInvoiceGenarateShowList[i].quoteCurrencyExRate;
                		invoiceGenerateData.submitTranshipment = data.lInvoiceGenarateShowList[i].submitTranshipment;
                		invoiceGenerateData.qutoRemarks = data.lInvoiceGenarateShowList[i].submitQuotRemarks;
                		invoiceGenerateData.flsRemarks = data.lInvoiceGenarateShowList[i].submitFLSRemarks;
                		invoiceGenerateData.submitDisableMode = data.lInvoiceGenarateShowList[i].submitDisableMode;
                		invoiceGenerateData.submitSubSlot = data.lInvoiceGenarateShowList[i].submitSubSlot;
                		invoiceGenerateData.submitLpo = '';
                		$scope.sendList.push(invoiceGenerateData);
				}
        		if ($scope.sendList.length > 0) {
            		$http.post('invoice/proformaInvoiceGenerate/generateInvoiceAuto', $scope.sendList).success(function(data) {
                	if (data) {
                		logger.logSuccess("Proforma Invoice Generated Successfully!");
                		$scope.hideCheck = false;


                	    $scope.getbookingSummaryReport(bookingSummaryForm, $scope.bookingSummary);
                    	// $state.go('app.finance.invoice.invoiceList');
                    	//$location.url('/invoice/proformaInvoiceSavedList?vesselCode=' + $scope.getinvoiceGenerateData.vesselCode + '&voyageId=' + $scope.getinvoiceGenerateData.voyageId);
                	}
            		}).error(function(data) {
                		logger.logError("Issue in Proforma Invoice Generation. Please check with Support team.");
                		$scope.hideCheck = false;
            		})
        		} else {
            		logger.logError("Issue in Proforma Invoice Generation. Please check with Support team.");
            		$scope.hideCheck = false;
        		}
					
					
		            /*$scope.rowCollection = $scope.rowCollection.concat(data.lInvoiceGenarateShowList);
        		    $scope.countryList = $scope.countryList.concat(data.lCountryCodeForInvoice);
            		$scope.message = data.messages;
            		if ($scope.message != "null" && $scope.message != "") {
                		var msg = $scope.message + "";
                		logger.logError(msg);
            		}
            		$scope.showEmptyLabel = $scope.rowCollection.length == 0 ? true : false;
            		console.log($scope.showEmptyLabel);
            		$scope.showingAlert($scope.rowCollection);
            		var BTLsubslotGOAPorts = ['INMRM','INGOA'];
            		var BTLsubslotCMBPorts = ['SAGT','JCT','CICT'];*/
				} else {
            		logger.logError("Quotation not available. Please check with Support team/Pricing Team.");
            		$scope.hideCheck = false;
				}
			}  else {
            		logger.logError("Quotation not available. Please check with Pricing Team.");
            		$scope.hideCheck = false;
				}
//            for (var j = 0; j < $scope.rowCollection; j++) {
//                ///for filtering goa to cmb loading and vice versa
//                if (data[j].submitSubSlot == 'BTL' && data[j].service=='IWCS' && BTLsubslotGOAPorts.indexOf(data[j].submitPol) > -1 && BTLsubslotCMBPorts.indexOf(data[j].submitPod) > -1) {
//                    $scope.BTLsubslotGOAtoCMBBLList.push(data[j].submitBlno);
//                }else if(data[j].submitSubSlot == 'BTL' && data[j].service=='IWCS' && BTLsubslotCMBPorts.indexOf(data[j].submitPol) > -1 && BTLsubslotGOAPorts.indexOf(data[j].submitPod) > -1){
//                    $scope.BTLsubslotCMBtoGOABLList.push(data[j].submitBlno);
//                }
//            }
        }).error(function(data) {

            logger.logError("Please Try Again");
            $scope.hideCheck = false;
        });

                if (data.message != null && data.message != '') {
					if (data.message == 'Mail has been sent!') {
                		logger.logSuccess("Mail has been sent!");
					} else if (data.message == 'Erro in mail sending.') {
                		logger.logError("Erro in mail sending.");
					}
				}
                
                ngDialog.close();
            } else {
                logger.logError("Not Requested!");
                ngDialog.close();
            }
        }).error(function(data) {
            console.log("data" + data);
        });
        
        //$location.path("/booking/proformabookingsummary/search");

    }

    $scope.closeDialog = function() {
        ngDialog.close();
    };
});

app.controller('proformaInvoiceReqCancelCtrl', function($scope, $location, $http, ngDialog, logger, data) {
    
    var bookId = data.bookDtlId;
    
    $scope.CancelConfirm = function() {
        $http.get('proformabooking/summary/cancelProformaInvoiceRequest?bookDtlId=' + bookId).success(function(data) {
            if (data.success == true) {
                logger.logSuccess("Proforma Invoice Requested Cancelled!");
                
                $scope.summaryReportList = $scope.summaryReportList.filter(function(obj) {

                    if(obj.bookDtlId == bookId){
                     obj.status = '';
                    }
                     return obj;
                 });
                
                ngDialog.close();
            } else {
                logger.logError("Not Cancelled!");
                ngDialog.close();
            }
        }).error(function(data) {
            console.log("data" + data);
        });
        
        //$location.path("/booking/proformabookingsummary/search");

    }

    $scope.closeDialog = function() {
        ngDialog.close();
    };
});


app.controller('bookingSummaryHelpCtrl', function($scope, $http, ngDialog, logger, $location) {
    $scope.closeHelpDialog = function() {
        ngDialog.close();
    };
});

/*app.controller('bookingsummaryViewCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService,$filter,sharedProperties){

 $scope.summaryReportList = [];
 $scope.grandReportList =[];
 $scope.slotheader =[];
 $scope.slotReportList =[];
 $scope.totContainerHdr=["20's","40's","Total Teus"];
 var bookingSummaryList =sharedProperties.getObject();
 $scope.summaryReportList = bookingSummaryList.lBookingSummary;
 $scope.messageHeaderList = bookingSummaryList.polPodHeaderList;
 console.log("karan");
 console.log($scope.summaryReportList);
 $scope.grandReportList = bookingSummaryList.grandReportList; 
 $scope.slotheader=$scope.grandReportList.slotSet;
 $scope.slotReportList=$scope.grandReportList.resultList;
 //angular.copy($scope.messageHeaderList,$scope.columnHeader);
 $scope.view = function(){
 $http.post('booking/summary/getReport',$scope.bookingSummary ).success(function(data) {
 if (data.success == true) {
 $scope.summaryReportList = data.lBookingSummary;
 // $scope.slotReportList = data.grandReportList;
 $scope.messageHeaderList = data.polPodSummaryHeaderList;
 //angular.copy($scope.messageHeaderList,$scope.columnHeader);
 }
 }).error(function(data) {
 logger.logError("Error Please Try Again");
 });
 };


 });*/

//for every port total calculated
app.filter('sumByST', function() {
    return function(data, key, pol, pod) {
        if (typeof (data) === 'undefined' || typeof (key) === 'undefined') {
            return 0;
        }

        var sum = 0;
        for (var i = data.length - 1; i >= 0; i--) {
            if (data[i]['pol'] == pol && data[i]['pod'] == pod)

                sum += data[i][key];
        }
        return sum;
    };
});

//grand total
app.filter('sumGrand', function() {
    return function(data, key) {
        if (typeof (data) === 'undefined' || typeof (key) === 'undefined') {
            return 0;
        }

        var sum = 0;
        for (var i = data.length - 1; i >= 0; i--) {
            sum += data[i][key];
        }
        return Math.round(sum);

    };

});

app.filter('sumGrandtotal', function() {
    return function(data, key, sum20) {
        if (typeof (data) === 'undefined' || typeof (key) === 'undefined') {
            return 0;
        }
        var sum = 0;
        for (var i = data.length - 1; i >= 0; i--) {
            sum += data[i][key][sum20];

        }
        return Math.round(sum);
    };

});

//For Sub Total

app.filter('sumSubTot', function() {

    return function(data, key, key1, POL) {
        if (typeof (data) === 'undefined' || typeof (key) === 'undefined') {
            return 0;
        }
        var sum = 0;
        for (var i = data.length - 1; i >= 0; i--) {
            if (data[i]['POL'] == POL)
                sum += parseInt(data[i][key][key1]);

        }
        return sum;
    };
});
