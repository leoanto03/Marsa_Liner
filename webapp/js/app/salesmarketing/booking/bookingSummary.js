'use strict';
app.controller('bookingsummarySearchCtrl', function(sharedProperties, $scope, $rootScope,$compile, $http, $location, $state, logger, $log, ngDialog, $modal, utilsService, $window, $filter, $controller, $timeout) {
    $scope.vesselList = [];
    $scope.sectorList = [];
    $scope.allocationList = [];
    $scope.utilizedList = [];
    $scope.slotList = [];
    $scope.subSlotList = [];
    $scope.polList = [];
    $scope.podList = [];
    $scope.fpodList = [];
    $scope.stackList = [];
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
        subSlot : '',
        slotshortName : '',
        vesselName : '',
        vesselId : '',
        voyageNo : '',
        sectorId : '',
        sectorName : '',
        stack : '',
        check : '',
        polMultiSelectList : [],
        podMultiSelectList : [],
        fpodMultiSelectList : []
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
    $scope.btlTotTeus =0;
    $scope.btlTotWeight =0;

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

    $scope.generateSel=function(id){
        $("#"+id).multiselect({
            maxHeight: 200,   
            includeSelectAllOption: true,
            disableIfEmpty: true,
            enableCaseInsensitiveFiltering: true,
            onDropdownHide: function (event) {
                
            }
          });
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

    $("#fpod").multiselect({
        maxHeight : 200,
        includeSelectAllOption : true,
        disableIfEmpty : true,
    });
    $("#multiselect-button").addClass("width_100 input-sm line-height-5");

    $scope.totContainerHdr = [ "20's", "40's", "Total Teus" ];
    $scope.getDropdownvalue = function() {

        $http.get('booking/summary/slot').success(function(datas) {
            $scope.slotList = datas.slotList;
            $scope.subSlotList = datas.subSlotList;
        });

        $http.get('booking/summary/stack').success(function(datas) {
            $scope.stackList = datas.stackList;
        });

        $http.get('booking/summary/vessel?formCode=' + $('#form_code_id').val()).success(function(data) {
            $scope.vesselList = data.vesselList;
            $scope.messageHeaderList = data.polPodSummaryHeaderList;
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
            pod : $scope.bookingSummary.podwithSeq,
            subSlot : $scope.bookingSummary.subSlot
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
        $http.post('booking/summary/service', voyageNo).success(function(data) {
            $scope.sectorList = data;
            $scope.bookingSummary.sectorId = data[0].sectorId;
            $scope.FetchPort(voyageNo);

        }).error(function(data) {
        });
    };

    $scope.utilizedTues = function(bookingSummary) {
        $http.post('booking/summary/getUtilizedTeus', bookingSummary).success(function(data) {
            if (data.utilizedList != null)
                $scope.utilizedList = data.utilizedList;
                $scope.getAllocationTues($scope.bookingSummary.vesselId, $scope.bookingSummary.sectorId);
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

            $http.post('booking/summary/getAllocationTeus', dataObject).success(function(data) {
                if (data.allocationList != null)
                    $scope.allocationList = data.allocationList;
                $scope.btlTotTeus = data.allocationList[0].slotallocteus;
                $scope.btlTotWeight = data.allocationList[0].slotallocweight;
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
                var uWeight = parseFloat(uvalue.utilizedWeight);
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
            $scope.allocationList[key].utilizedTues =  Math.round($scope.allocationList[key].utilizedTues);
            $scope.allocationList[key].utilizedWeight = Math.round($scope.allocationList[key].utilizedWeight);
            //   });
        });

    }

    //Get Pol dropDown 
    $scope.FetchPort = function(voyageNo) {
        $http.post('booking/summary/pol', voyageNo).success(function(data) {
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

        $http.post('booking/summary/pod', voyageNo).success(function(data) {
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
 		$http.get('app/TransQuotSel/getPort').success(function(datas) {
        	$scope.fpodList = datas;
        	$scope.cleardata('fpod');
    	}).error(function(data) {
	    });

    };
    $scope.cleardata=function(id){
        $timeout(function() {
            $("#"+id).multiselect('deselectAll', false);
            $("#"+id).multiselect('updateButtonText');
            $("#"+id).multiselect('rebuild');
        
        }, 2, false);
    }

    $scope.generateSel('fpod');

    $scope.getbookingSummaryReport = function(bookingSummaryForm, bookingSummary) {
        $http.post('booking/summary/getReport', $scope.bookingSummary).success(function(data) {
            if (data.success == true) {
                $scope.summaryReportList = data.lBookingSummary;
                console.log("list")
                console.log($scope.summaryReportList)
                $scope.grandReportList = data.grandReportList;
                $scope.slotheader = $scope.grandReportList.slotSet;
                $scope.slotReportList = $scope.grandReportList.resultList;
                console.log("slotReportList");
               if(data.checking==true){
                $scope.bookingSummary.check='true';
               }else{
                   $scope.bookingSummary.check='false';
               }
                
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
                $scope.utilizedTues($scope.bookingSummary);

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
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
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
            fpod : '',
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
        if (summaryReportList.length == 0) {
            logger.logError("Please click get summary first and then try!");
        } else if (summaryReportList.length >  0) {
            $http.post("booking/summary/generateExcel",objWholeData).success(function(response) {
                
                $('#exportXl').append('<a id="tbExcelExport" stype="display:none" href="filePath/BookingSummary.xlsx" download="BookingSummary.xlsx"></a>');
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
            logger.log("No Records Found.");
        }

    }
    
    $http.post('app/dashboard/getUserObj').success(function(datas){
        $scope.userId = datas.userId;
    })
    
    $scope.excelWhl = function(bookingSummary, summaryReportList, messageHeaderList) {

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

        $http.post("booking/summary/generateExcelWhl",objWholeData).success(function(response) {
                
                   $('#exportXl').append('<a id="tbExcelExport" stype="display:none" href="filePath/BookingSummaryWHL.xlsx" download="BookingSummaryWHL.xlsx"></a>');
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
    
	$scope.excelEVG = function(bookingSummary, summaryReportList, messageHeaderList) {
		var groupHeaderSelectedList = $filter('filter')($scope.messageHeaderList, {
			visible: true
		}, true);
		var objWholeData = {
			'headerDetails': bookingSummary,
			'lBookingSummary': summaryReportList,
			'slotSet': $scope.slotheader,
			'resultList': $scope.slotReportList,
			'polPodSummaryHeaderList': groupHeaderSelectedList,
		};
		$http.post("booking/summary/generateExcelEVG", objWholeData).success(function(response) {
			$('#exportXlEVG').append('<a id="tbExcelExportEVG" stype="display:none" href="filePath/BookingSummaryEVG.xlsx" download="BookingSummaryEVG.xlsx"></a>');
			$("#tbExcelExportEVG").bind('click', function() {
			});
			$('#tbExcelExportEVG').simulateClick('click');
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

        $http.post("booking/summary/draftExcel", objWholeData).success(function(response) {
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

            $http.post("booking/summary/sendEmail", objWholeData).success(function(response) {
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
                    url : "booking/summary/uploadfile",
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


app.filter('sumByST', function () {
    return function (items, columnId, pol, pod) {
        if (!items || !columnId) return 0;

        let sum = items
            .filter(item => item.pol === pol && item.pod === pod)
            .reduce((total, item) => total + parseFloat(item[columnId] || 0), 0);

        // Formatting logic:
        if (sum % 1 === 0) {
            return sum; // Return whole number if no decimal part
        } else {
            return (Math.round(sum * 100) / 100); // Round only if more than 2 decimal places
        }
    };
});
