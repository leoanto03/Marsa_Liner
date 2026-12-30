'use strict';
app.factory('DEPARTUREREPORTADD', function($http, $q, logger) {
    var DEPARTUREREPORTADD = new Object();
    DEPARTUREREPORTADD.add = function(departureReport) {
        var departureReportData = $q.defer();
        $http.post('app/operations/departurereport/add', departureReport).success(function(departureReportResultBean) {
            if (departureReportResultBean.success == true) {
                debugger;
                departureReportData.resolve(departureReportResultBean);
            } else {
                if (departureReportResultBean.message == '') {
                    //logger.logError("Error Please Try Again");
                } else {
                    logger.logError(departureReportResultBean.message);
                }
            }
        }).error(function(data) {
           // logger.logError("Error Please Try Again");
        });
        return departureReportData.promise
    }
    DEPARTUREREPORTADD.checkExist = function(departureReport) {
        var departureReportData = $q.defer();
        var departureReportList;
        $http.post('app/operations/departurereport/checkAlreadyExist',departureReport).success(function(departureReportResultBean) {
            departureReportList = departureReportResultBean;
            departureReportData.resolve(departureReportList);
        }).error(function(data) {
           // logger.logError("Error Please Try Again");
        });
        return departureReportData.promise
    }
    return DEPARTUREREPORTADD;
});
app.controller('vesselDepartureReportAddCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService, sharedProperties, $state, DEPARTUREREPORTADD, validationService, toaster,$controller,$timeout) {
    $scope.departureReport = {
        vesselCode : '',
        vesselName : '',
        voyageId : '',
        port : '',
        portCode : '',
        departureId : '',
        tugUnBirthTime : '',
        gearBox : '',
        gearBox20 : 0,
        gearBox40 : 0,
        commencedDischarge : '',
        completedDischarge : '',
        commencedLoading : '',
        vesselReadyForSail : '',
        pobForSailing : '',
        noOfTugsForSailing : 0,
        portStayDays : 0,
        portStayHours : 0,
        vesselUnberthed : '',
        cosp : '',
        sailingDelayHrs : '',
        sailingDelayMin : '',
        operationalDelayHrs : '',
        operationalDelaymin : '',
        vesselRelatedHrs : '',
        vesselRelatedMin : '',
        nextport : '',
        etaNextPort : '',
        dftAft : '',
        dftFwd : '',
        speed : '',
        hatchCoverMoves : '',
        totalHatchCoverMoves : '',
        miscellaneousCost : '',
        slotLoss : '',
        tug1Hour : '',
        tug1Min : '',
        tug2Hour : '',
        tug2Min : '',
        tug3Hour : '',
        tug3Min : '',
        tug4Hour : '',
        tug4Min : '',
        tug1hp : '',
        tug2hp : '',
        tug3hp : '',
        tug4hp : '',
        activeStatus : '',
        tonnageDues : '',
        holiday : '',

        foConsumpionQty : '',
        goConsumptionQty : '',
        fuelSuppliedDate : '',
        foSuppliedQty : '',
        foSuppliedRate : '',
        goSuppliedQty : '',
        goSuppliedRate : '',
        
        lsFoqty : '',
        lsFoRate : '',
        lsMgoQty : '',
        lsMgoRate : '',
        hsFoQty : '',
        hsFoRate : '',
        vlsFoQty : '',
        vlsFoRate : '',
        noOfPilotage : '',
        dieselPrice : '',
        customsOvertimeHrsLoading : '',
        customsOvertimeHrsDischarge : '',
        lashingUnlashingEmptyCont : '',
        lashingUnlashingFullCont : '',
        itt20Container : '',
        itt40Container : '',
        itt45Container : '',
		ittEmpty20Container: '',
		ittEmpty40Container: '',
        hkgTugInTime : '',
        hkgTugOutTime : '',
        bunkerAdjHours : '',
        lashingUnlashing : '',
        nmOverTenMiles : '',
        noOfWatchman : '',
        noOfShift : '',
        craneOtHours : '',
        suezCanalTransitCharges : '',
        shorePowerUsage : '',
        lashingUnlashingContainerCountOnHoliday : '',
        lashingUnlashingContainerCountAfterMidNight : '',
        reHatchCover : '',
        hatchCoverMovesDuringTheHoliday : '',
        hatchCoverMovesAfterMidNight : '',

        estimateOverTime : '',
        pilotHrs : '',
        moorBoattHrs : '',
        company : '',
        onDeck : 0,
        underDeck : 0,
        numOfBerth : '',
        tugOvertime :'NO',
        pilotageRiverHrs : '',
        pilotageSeaHrs : '',
        sdremarks:'',
        shifting :'NO',
        additionalShifting :'NO',
//        dardanellesPassage : 'NO',
        tugServiceWithoutShipAid :'NO',
        tugPushing :'NO',
        doubleBanging : 'NO',
        currency:'',
        fromCurrency:'',
        toCurrency:'',
        defExchangeRate:'',
        berthOneAndTwo : 'NO',
        departureSpeedBoatHrs : '',
        additionalTugUsed :'NO',
        motorBoatUsedDays : '',
        noOfGangsUsed : '',
        numberOfMarineEventAlert : '',
        shipGarbageVolume : '',
		numberOfRopesUsed: '',
		totalOilConsumption: '',
		fuelPriceForMgo: '',
		lashingUnlashingCtnr: '',
		hatchCoverOvertimeShift: [],
		noOfOvertimeHatchesShift1: '0',
		noOfOvertimeHatchesShift2: '0',
		noOfOvertimeHatchesShift3: '0',
		noOfOvertimeHatchesShift4: '0',
		scnt: 0,
		sdrRate: 0,
		southBondVessel: 'NO',
		northBondVessel: 'NO',
		tiresOnDeck: 0,
		berthToBerthShifting: 'NO',
		hatchCoverCbmM3: '',
		
		 bunkerSupplyDate: '', bunkerSupplyFoQty: '', bunkerSupplyDoQty: '', bunkerSupplyDoDate: '',
		 
	        vesselReadyForSailFoQty: '', vesselReadyForSailDoQty: '', vesselReadyForSailDoDate: '',
	       
	        pobForSailingFoQty: '', pobForSailingDoQty: '', pobForSailingDoDate: '',
	
	        vesselUnberthedFoQty: '', vesselUnberthedDoQty: '', vesselUnberthedDoDate: '',

	        bospDate: '', bospFoQty: '', bospDoQty: '', bospDoDate: ''
            };
            
            
	$scope.tugsMand = {
		mandTugsUsed: 0,
		isBowThrustOpr: 'N',
		bowThrustUsed: 0,
		mandRemarks: ''
	}
	
	
    $scope.getVslFlag = "";
    $scope.isFOApproved = false;
    $scope.isGOApproved = false;
    $scope.hourList = [];
    $scope.minuteList = [];
    $scope.isEdit = false;
    $scope.noOfTugsForSailingList = [ 0, 1, 2, 3, 4, 5, 6, 7, 8 ];
    $scope.portStayTimeList = [ 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12 ];
    $scope.portStayDaysList = [ 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31 ];
    $scope.saveClick=false;
    $scope.dateErrorMsg='';
    $scope.dateCheck = false;
    $scope.cur = '';
    $scope.exchange = '';
	
	$scope.hatchCoverOvertimeShiftList = [
		{id : "02:01-08:00", text : "02:01 AM - 08:00 AM"},
		{id : "08:01-14:00", text : "08:01 AM - 14:00 PM"},
		{id : "14:01-20:00", text : "14:01 PM - 20:00 PM"},
		{id : "20:01-02:00", text : "20:01 PM - 02:00 AM"},
	];
	
	$scope.berthToBerthShiftingPorts = ['EGALI','EGALY','EGDAM','EGEDI','EGEDK','EGPSD','EGPSE'];
    $scope.libyaPorts = ['LYKHO', 'LYMRA', 'LYBEN'];
 
    $scope.departureReportDtlList = function() {
        var giRow = {
                select : '',
                subAccountCode: '',
                accountHead : '',
                amount : '',
                description : '',
                costType : '',
                currency : '',
                exChange :'',
                cost : '',
                remarks : '',
                files:[]
               
        };
        //$scope.departureReport.miscelList.push(giRow);
    }
    
    $scope.isValidNumber = function (val) {
        if (val === null || val === undefined || String(val).trim() === '') return true;
        return /^\d*\.?\d+$/.test(String(val).trim());
    };
    
    $scope.addRow = function(miscelList) {
       
        var table = {
                select : '',
                subAccountCode: '',
                description : '',
                costType : '',
                currency : $scope.cur,
                exChange :$scope.exchange,
                amount :'',
                cost : '',
                remarks : '',
                files:[]
        };
        $scope.departureReport.miscelList.push(table);
    };
    
    $scope.removeRow = function(GItable) {
        debugger;
        $scope.tablerow = [];
        angular.forEach(GItable, function(row, index) {
            var check = row.select;
            if (check == undefined || check == "") {
                $scope.tablerow.push(row);
            } else {

            }
        });
        $scope.departureReport.miscelList = $scope.tablerow;
    };
    
    
    $scope.depaturePortCur = function(){
        
    $http.post('app/operations/departurereport/getPortCurrency', $scope.departureReport).success(function(resultBean) {
        
        $scope.cur = resultBean.currency;
        $scope.calculate($scope.cur);
     });
    };
    
    $scope.calculate = function(sac){
//        if(sac.currency=='USD'){
//          sac.exChange =1;
//          $scope.cal (sac);
//      }else{
//          sac.exChange =0;
//          $scope.cal (sac);
//      }
        
        $scope.departureReport.currency = sac;
        
        $http.post('app/operations/departurereport/getExchangeRate', $scope.departureReport).success(function(resultBean) {
            
            $scope.exchange = resultBean.exchangeRate;
            $scope.departureReport.fromCurrency = resultBean.fromCurrency;
            $scope.departureReport.toCurrency = resultBean.toCurrency;
            $scope.departureReport.defExchangeRate = resultBean.defExchangeRate;
        });
      };
      
      $scope.cal = function (cos) {
          
//          if(parseFloat(cos.exChange) < $scope.departureReport.fromCurrency || parseFloat(cos.exChange) > $scope.departureReport.toCurrency){
//              logger.logError("Please Enter Exchange Rate Between "+$scope.departureReport.fromCurrency+" and "+
//                      $scope.departureReport.toCurrency);       
//              cos.exChange=0;
//          } else {
              
              if(cos.currency == 'USD'){
                  
                  cos.amount = (cos.cost * cos.exChange).toFixed(2);
              }else {
                   cos.amount = (cos.cost / cos.exChange).toFixed(2);
              }
       //   }
           
      };
      
      $scope.calAmt = function (cosAmt){
          
          if(cosAmt.currency == 'USD'){
              
              cosAmt.cost = (cosAmt.amount / cosAmt.exChange).toFixed(2);
              
          }else {
              cosAmt.cost = (cosAmt.amount * cosAmt.exChange).toFixed(2);
          }
      };
      
      $scope.$watch('departureReport.port', function(newValue, oldValue) {
          if (newValue != '' && newValue != undefined) {
              var portSplit = newValue.split("-");
              var portSeq = portSplit[0].trim();
              var portCode = portSplit[1].trim();
              
              var reqData = {
                  voyageId: $scope.departureReport.voyageId,
                  portCode: portCode,
                  portSeq: portSeq
              };
              
              // Fetch Arrival ROB data for validation
              $http.post('app/operations/departurereport/getArrivalRobData', reqData).success(function(data) {
                  if(data.success) {
                      $scope.arrivalPilotAwayFoQty = data.pilotAwayFoQty;
                      $scope.arrivalPilotAwayDoQty = data.pilotAwayDoQty;
                  }
              });
          }
      });

      $scope.robQuantityValidation = function(departureReport) {
          var isValid = true;
          var errorMsg = "";

          var getFloat = function(val) {
              if (val === null || val === undefined || val === '') return null;
              return parseFloat(val);
          };

          var bunkerFo = getFloat(departureReport.bunkerSupplyFoQty);
          var bunkerDo = getFloat(departureReport.bunkerSupplyDoQty);

          var arrPilotFo = getFloat($scope.arrivalPilotAwayFoQty);
          var rfsFo = getFloat(departureReport.vesselReadyForSailFoQty);
          var pobFo = getFloat(departureReport.pobForSailingFoQty);
          var unbFo = getFloat(departureReport.vesselUnberthedFoQty);
          var bospFo = getFloat(departureReport.bospFoQty);

          var arrPilotDo = getFloat($scope.arrivalPilotAwayDoQty);
          var rfsDo = getFloat(departureReport.vesselReadyForSailDoQty);
          var pobDo = getFloat(departureReport.pobForSailingDoQty);
          var unbDo = getFloat(departureReport.vesselUnberthedDoQty);
          var bospDo = getFloat(departureReport.bospDoQty);

          // FO Validation (Chronological decrease)
          if (bunkerFo === null || bunkerFo <= 0) { 
              if (arrPilotFo !== null && rfsFo !== null && rfsFo > arrPilotFo) { isValid = false; errorMsg += "Vessel Ready For Sail VLSFO Qty cannot be greater than Arrival Report Pilot Away/FWE VLSFO Qty.\n"; }
              if (rfsFo !== null && pobFo !== null && pobFo > rfsFo) { isValid = false; errorMsg += "POB for Sailing VLSFO Qty cannot be greater than Vessel Ready For Sail VLSFO Qty.\n"; }
              if (pobFo !== null && unbFo !== null && unbFo > pobFo) { isValid = false; errorMsg += "Vessel Unberthed VLSFO Qty cannot be greater than POB for Sailing VLSFO Qty.\n"; }
              if (unbFo !== null && bospFo !== null && bospFo > unbFo) { isValid = false; errorMsg += "BOSP VLSFO Qty cannot be greater than Vessel Unberthed VLSFO Qty.\n"; }
          }

          // DO Validation (Chronological decrease)
          if (bunkerDo === null || bunkerDo <= 0) { 
              if (arrPilotDo !== null && rfsDo !== null && rfsDo > arrPilotDo) { isValid = false; errorMsg += "Vessel Ready For Sail LSMGO Qty cannot be greater than Arrival Report Pilot Away/FWE LSMGO Qty.\n"; }
              if (rfsDo !== null && pobDo !== null && pobDo > rfsDo) { isValid = false; errorMsg += "POB for Sailing LSMGO Qty cannot be greater than Vessel Ready For Sail LSMGO Qty.\n"; }
              if (pobDo !== null && unbDo !== null && unbDo > pobDo) { isValid = false; errorMsg += "Vessel Unberthed LSMGO Qty cannot be greater than POB for Sailing LSMGO Qty.\n"; }
              if (unbDo !== null && bospDo !== null && bospDo > unbDo) { isValid = false; errorMsg += "BOSP LSMGO Qty cannot be greater than Vessel Unberthed LSMGO Qty.\n"; }
          }

          if (!isValid) {
              logger.logError(errorMsg);
          }
          return isValid;
      };
      
      
   // ADDED BY Gokul
      
  ////upload
      $scope.upload = false;

      $rootScope.uploadFile = function(files) {
          
          for(var i=0;i<files.length;i++){
              $scope.excelfile = files[i];
              
               }

      }
      
      
      $scope.files = [];
      $scope.addFile = function(i) {
          var obj = []

          if ($scope.checkundefined($scope.excelfile)) {
              logger.logError("Please select the Image");
          } else {
              obj = $filter('filter')($scope.departureReport.miscelList[i].files, {
                  filename : $scope.excelfile.name
              }, true);
          }

          if (obj != undefined && obj.length > 0) {
              logger.logError($scope.excelfile.name + "  already Added");
          } else {
              
 //             $scope.files.push($scope.excelfile);
              
              $scope.files.push({
                  file: $scope.excelfile,
                  index: i,
                  description: $scope.departureReport.miscelList[i].description
              });
              
              $scope.departureReport.miscelList[i].files.push({
                  filename : $scope.excelfile.name,
                  filepath : ''
              });

          }

      } 
      
    /// download
      $scope.downloadNewFile = function(id)
       {
          $timeout(function(){ $("#tbnewExport"+id).simulateClick('click')},100);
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


      // delete
      /*$scope.deleteuploadfiles = function(sNo,i,file) { 
          $scope.departureReport.miscelList[i].files.splice(sNo, 1);
      }*/
      
      $scope.deleteuploadfiles = function(filelist,filename,index,i) {
          $scope.tempfiles = [];
          $scope.tempfilename = [];
          $scope.departureReport.miscelList[i].files[index].filename = filename;
          console.log($scope.departureReport.miscelList[i]);
          angular.forEach($scope.files, function(row, index) {
              if (filename != row.name) {
                  $scope.tempfiles.push(row);
              }

          });
          
           var myURL = 'app/operations/departurereport/deleteFile';
      $http({
          method : 'post',
          url : myURL,
          data : filelist[index],
      }).success(function(data) {
          if (data == true) {
              angular.forEach(filelist, function(row, index) {
             if (filename != row.filename) {
                  $scope.tempfilename.push(row);
              }

          });
          }
      })
      $timeout(function() {
          }, 100);
          $scope.files = $scope.tempfiles;
          $scope.departureReport.miscelList[i].files = $scope.tempfilename;

      }
      
      
      $scope.checkundefined = function(value) {
          var invalid = false;
          if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
              invalid = true;
          }
          return invalid;

      }

	  $scope.showSelectivity = function(id) {
	  	console.log("show selectivity called : ");
	  	//$scope.cleardata(id);

	  	$timeout(function() {
	  		generateSelectivity(id);
	  	}, 1000);
	  }

	  $scope.$watch('departureReport.hatchCoverOvertimeShift', function (newVal) {
	      console.log('Selected shifts:', newVal);
		  
		  if (!newVal || !Array.isArray(newVal)) {
	          $scope.departureReport.noOfOvertimeHatchesShift1 = '0';
	          $scope.departureReport.noOfOvertimeHatchesShift2 = '0';
	          $scope.departureReport.noOfOvertimeHatchesShift3 = '0';
	          $scope.departureReport.noOfOvertimeHatchesShift4 = '0';
	          return;
	      }

	      // Reset values if their shift is not selected
	      if (!newVal.includes('02:01-08:00')) {
	          $scope.departureReport.noOfOvertimeHatchesShift1 = '0';
	      }
	      if (!newVal.includes('08:01-14:00')) {
	          $scope.departureReport.noOfOvertimeHatchesShift2 = '0';
	      }
	      if (!newVal.includes('14:01-20:00')) {
	          $scope.departureReport.noOfOvertimeHatchesShift3 = '0';
	      }
	      if (!newVal.includes('20:01-02:00')) {
	          $scope.departureReport.noOfOvertimeHatchesShift4 = '0';
	      }
			  
	  }, true);
      
      // END
   
    var departureReportId = $location.search().departureReportId;
    if (departureReportId == undefined) {
        $scope.departureReport.vesselCode = $location.search().vesselCode;
        $scope.departureReport.voyageId = $location.search().voyageId;
        $scope.departureReport.port = $location.search().port;
        var departureReportResultBean = DEPARTUREREPORTADD.add($scope.departureReport);
        departureReportResultBean.then(function(data) {
            if (data.success == true) {
                $scope.departureReport = data.departureReportBean;
                $scope.departureReport.miscelList=[];   
                $scope.departureReportDtlList();
                $scope.hourList = data.hourList;
                $scope.minuteList = data.minuteList;
                for(var index in $scope.departureReport.bunkerTypeList){
                    console.log("anandh");
                    console.log($scope.departureReport.bunkerTypeList[index].bunkerId);
                    if($scope.departureReport.bunkerTypeList[index].bunkerId == 'BT001'){
                        var bunkerFuelQuantity = parseFloat($scope.departureReport.bunkerTypeList[index].robArrival);
                        $scope.departureReport.bunkerTypeList[index].bunkerDeparture = bunkerFuelQuantity;
                        break;
                    }
                }
            }
        });
        $scope.departureReport.miscelList=[];   
        $scope.departureReportDtlList();
        $scope.depaturePortCur();
        $scope.isEdit = false; 

		$scope.showSelectivity('hatchCoverOvertimeShiftDropdown');
    } else {

        $http.post('app/operations/departurereport/edit', departureReportId).success(function(resultBean) {
            if (resultBean.success == false) {
              //  logger.logError("Please try again later.");
            } else {
                $scope.departureReport = resultBean.departureReportBean;
                $scope.bunkerTypeList = $scope.departureReport.bunkerTypeList;
                $scope.tugsMand = $scope.departureReport.tugsMand;
                $scope.departureReport.noOfTugsForSailing = resultBean.departureReportBean.noOfTugsForSailing.toString();
                $scope.departureReport.portStayDays = resultBean.departureReportBean.portStayDays;
                $scope.departureReport.portStayHours = resultBean.departureReportBean.portStayHours;
                $scope.hourList = resultBean.hourList;
                $scope.minuteList = resultBean.minuteList;
                $scope.isEdit = true;   
        
              
               // $scope.departureReport.activeStatus =resultBean.departureReportBean.activeStatus;
                               
                $scope.oldbunkerTypeList = angular.copy($scope.departureReport.bunkerTypeList);
                $scope.olddepartureReport = angular.copy($scope.departureReport);
                $scope.olddepartureReport.noOfTugsForSailing = angular.copy($scope.departureReport.noOfTugsForSailing);
                $scope.olddepartureReport.portStayDays = angular.copy($scope.departureReport.portStayDays);
                $scope.olddepartureReport.portStayHours = angular.copy($scope.departureReport.portStayHours);
                
                if($scope.departureReport.goStatus == 'A'){
                  $scope.isGOApproved = true;
                }
                if($scope.departureReport.foStatus == 'A'){
                    $scope.isFOApproved = true;
                 }
                console.log($scope.departureReport);
                
				$http.post('app/operations/departurereport/getDischargeLoadlist', departureReportId).success(function(resultBean) {
					if (resultBean.success == false) {
						//  logger.logError("Please try again later.");
					} else {
						$scope.departureReport = resultBean.departureReportBean;
						$scope.showSelectivity('hatchCoverOvertimeShiftDropdown');
					}
				}).error(function(data) {
					console.log("data" + data);
				});

               
                
                for(var i = 0; i < $scope.departureReport.miscelList.length; i++){
                    console.log($scope.departureReport.miscelList[i].files);
                    for(var j = 0; j < $scope.departureReport.miscelList[i].files.length; j++){
                        
                      var filename = $scope.departureReport.miscelList[i].files[j].filename;
                      // Replace this with the actual filename you have
                      
                      var fileType = getFileTypeFromFilename(filename);
                      
                      var file = new File([''], filename, { type: fileType });
                      
                     var dummyElement = document.createElement('input');
                     dummyElement.type = 'file';
                     dummyElement.style.display = 'none'; // Hide the element

                     

                   //  $rootScope.uploadFileEdit(file);
                     
                         
                         $scope.excelfile = file;
                         
                         $scope.files.push({
                             file: $scope.excelfile,
                             index: i,
                             description: $scope.departureReport.miscelList[i].files[j].description
                         });

                        
                    /*$scope.files.push({
                        file: $scope.departureReport.miscelList[i].files[j].filename,
                        index: i,
                        description: $scope.departureReport.miscelList[i].files[j].description
                    });*/
                }
               }
                
                
                $scope.depaturePortCur();
            }
            
        }).error(function(data) {
            console.log("data" + data);
        });
    }
    
    function getFileTypeFromFilename(filename) {
        var extension = filename.split('.').pop().toLowerCase();
        
        // Define a mapping of common file extensions to MIME types
        var mimeTypes = {
            'pdf': 'application/pdf',
            'xlsx': 'application/vnd.openxmlformats-officedocument.spreadsheetml.sheet',
            // Add more file extensions and their MIME types as needed
        };

        return mimeTypes[extension] || '';
    }
    
    $scope.oilSupplyReceive = function(bunkerId,bunkerReceived){
        if(bunkerId=='BT001'){
            $scope.departureReport.foSuppliedQty = bunkerReceived;
        }else if(bunkerId=='BT002'){
            $scope.departureReport.goSuppliedQty = bunkerReceived;
        }else if(bunkerId=='BT009'){
            $scope.departureReport.lsFoqty = bunkerReceived;
        }else if(bunkerId=='BT010'){
            $scope.departureReport.lsMgoQty = bunkerReceived;
        }else if(bunkerId=='BT011'){
            $scope.departureReport.hsFoQty = bunkerReceived;
        }else if(bunkerId=='BT012'){
            $scope.departureReport.vlsFoQty = bunkerReceived;
        }
    }
    
    $scope.foSupplyReceive = function(qty){
        for(var i=0;i<$scope.departureReport.bunkerTypeList.length;i++){
            if($scope.departureReport.bunkerTypeList[i].bunkerId=='BT001'){
                $scope.departureReport.bunkerTypeList[i].bunkerReceived=qty;
            }
        }
    }
    
    $scope.goSupplyReceive = function(qty){
        for(var i=0;i<$scope.departureReport.bunkerTypeList.length;i++){
            if($scope.departureReport.bunkerTypeList[i].bunkerId=='BT002'){
                $scope.departureReport.bunkerTypeList[i].bunkerReceived=qty;
            }
        }
    }
    
    // Ls Fuel Oil
    $scope.lsFuelOilReceive = function(qty){
        for(var i=0;i<$scope.departureReport.bunkerTypeList.length;i++){
            if($scope.departureReport.bunkerTypeList[i].bunkerId=='BT009'){
                $scope.departureReport.bunkerTypeList[i].bunkerReceived=qty;
            }
        }
    }
    
    // LSMGO
    $scope.lsMGOReceive = function(qty){
        for(var i=0;i<$scope.departureReport.bunkerTypeList.length;i++){
            if($scope.departureReport.bunkerTypeList[i].bunkerId=='BT010'){
                $scope.departureReport.bunkerTypeList[i].bunkerReceived=qty;
            }
        }
    }
    
    // HSFO
    $scope.hsFOReceive = function(qty){
        for(var i=0;i<$scope.departureReport.bunkerTypeList.length;i++){
            if($scope.departureReport.bunkerTypeList[i].bunkerId=='BT011'){
                $scope.departureReport.bunkerTypeList[i].bunkerReceived=qty;
            }
        }
    }
    
    // VLSFO
    $scope.vlSFOReceive = function(qty){
        for(var i=0;i<$scope.departureReport.bunkerTypeList.length;i++){
            if($scope.departureReport.bunkerTypeList[i].bunkerId=='BT012'){
                $scope.departureReport.bunkerTypeList[i].bunkerReceived=qty;
            }
        }
    }
    
    $scope.checkDepartureExist = function(departureReportForm){
//        $('#add').attr('disabled',true);
        var resultBean = DEPARTUREREPORTADD.checkExist($scope.departureReport);
        resultBean.then(function(data){
            if(data.success == true){
               $scope.save(departureReportForm);
            }else{
//                $('#add').attr('disabled',false);
                logger.logError(data.message);
            }
        });
    }
    
    $scope.$watch('departureReport.voyageId', function(newValue, oldValue) {
        //  $scope.departureReport.port = '';
          $scope.portList1 = [];
          if(newValue != ''){
              $scope.getPortList();
          }
      });

     
      $scope.getPortList = function(){
          
          $http.post('app/operations/departurereport/portList',$scope.departureReport).success(function(departureReportResultBean) {
             
              $scope.portList1 = departureReportResultBean.portList;
              
              if($scope.portList1!=undefined){
              $scope.setactivestatus();
              
 
              }
           
          }).error(function(data) {
              //logger.logError("Error Please Try Again");
          });
          
      };
      $scope.tuesCheck =false;
      $scope.setactivestatus = function(){   
          debugger;
          if ($scope.departureReport.port!='' && $scope.departureReport.port!=undefined)
              {
              var port = $scope.departureReport.port;
              var portSplit = port.split("-");
              var portCode = portSplit[1].trim();
              //get Company by port
           
                  $http.post('app/operations/departurereport/getCompany', portCode).success(function(data) {                  
                      console.log(data);
                      var company = data.companyId;
                      if(company == "C0017" || (company == "C0011" && (portCode == 'PICT' || portCode == 'KGTL')) || (portCode == 'MYPKL' || portCode == 'MYPKG')){
                          //$scope.departureReport.activeStatus ='Y';
                          $scope.tuesCheck =true;
                         
                      }
                      console.log("Setting Active status ");
                   
                  });
             
         
          
          
              }
        }
      
      
      $scope.tonnageCheck =false;
      if ($scope.departureReport.port!='' && $scope.departureReport.port!=undefined)
      {
      var port = $scope.departureReport.port;
      var portSplit = port.split("-");
      var portCode = portSplit[1].trim();
      //get Company by port
   
          $http.post('app/operations/departurereport/getCompany', portCode).success(function(data) {                  
              console.log(data);
              var company = data.companyId;
              if(company == "C0002"){
                  //$scope.departureReport.activeStatus ='Y';
                  $scope.tonnageCheck =true;
                 
              }
              console.log("Tonnage Check status ");
           
          });
   }
      
      
      
      
     /* $scope.setactivestatus = function(){   
          debugger;
          if ($scope.departureReport.port!='' && $scope.departureReport.port!=undefined){
          
              if($scope.departureReport.company == "C0017" || "C0011"){
                 if( value.company=$scope.departureReport.port){
                  $scope.departureReport.activeStatus ='Y';
                 }
              }
              console.log("Setting Active status ");
          
          
              }
        }*/
     
      
      
      
    
      
//    $scope.$watch('[departureReport.commencedLoading,departureReport.completedLoading]', function(newValue) {
//        debugger;
//       
//        if (newValue != "") {
//            if ($scope.departureReport.commencedLoading != '' && $scope.departureReport.completedLoading != '') {
//                var fromDateTime = $scope.departureReport.commencedLoading;
//                var toDateTime = $scope.departureReport.completedLoading;
//               var  fDarray = fromDateTime.split(" ");
//               var fromDate = fDarray[0];
////               var startTime = moment(fDarray[1] , 'h:mm' );
//               var startTime =fDarray[1];
//               
//               var  tDarray = toDateTime.split(" ");
//               var toDate = tDarray[0];
//             //  var endTime = moment(tDarray[1] , 'h:mm');
//               var endTime = tDarray[1];
//               
//               
//               fromDate = fromDate.split("/");
//               fromDate = fromDate[2]+","+ fromDate[1]+","+ fromDate[0];
//               var fromDT = new Date(fromDate+" "+startTime);
//               toDate = toDate.split("/");
//                toDate = toDate[2]+","+ toDate[1]+","+ toDate[0];
//                var toDT = new Date(toDate+" "+endTime);
//                if(fromDT >= toDT)/* && (startTime.getTime() >= endTime.getTime()))*/ {
//             /*  $scope.arrivalReport.harbourDate = '';*/
//                    $scope.departureReport.completedLoading = '';
//                    logger.logError("completedLoading should be greater than commencedLoading");
//                }
//            }
//        }
//    });
//    $scope.$watch('[departureReport.commencedDischarge,departureReport.completedDischarge]', function(newValue) {
//        debugger;
//       
//        if (newValue != "") {
//            if ($scope.departureReport.commencedDischarge != '' && $scope.departureReport.completedDischarge != '') {
//                var fromDateTime = $scope.departureReport.commencedDischarge;
//                var toDateTime = $scope.departureReport.completedDischarge;
//               var  fDarray = fromDateTime.split(" ");
//               var fromDate = fDarray[0];
////               var startTime = moment(fDarray[1] , 'h:mm' );
//               var startTime =fDarray[1];
//               
//               var  tDarray = toDateTime.split(" ");
//               var toDate = tDarray[0];
//             //  var endTime = moment(tDarray[1] , 'h:mm');
//               var endTime = tDarray[1];
//               
//               
//               fromDate = fromDate.split("/");
//               fromDate = fromDate[2]+","+ fromDate[1]+","+ fromDate[0];
//               var fromDT = new Date(fromDate+" "+startTime);
//               toDate = toDate.split("/");
//                toDate = toDate[2]+","+ toDate[1]+","+ toDate[0];
//                var toDT = new Date(toDate+" "+endTime);
//                if(fromDT >= toDT)/* && (startTime.getTime() >= endTime.getTime()))*/ {
//             /*  $scope.arrivalReport.harbourDate = '';*/
//                    $scope.departureReport.completedDischarge= '';
//                    logger.logError("completedDischarge should be greater than commencedDischarge");
//                }
//            }
//        }
//    });
    
    // light dues check
    /*$scope.$watch('departureReport.activeStatus', function(newValue, oldValue) {
        if (newValue == 'N') {
            var port = $scope.departureReport.port;
            var portSplit = port.split("-");
            var portCode = portSplit[1];
            $http.post('app/operations/departurereport/getCompany', portCode).success(function(data) {                  
                console.log(data);
                var company = data.companyId;
                if(company == "C0017" || (company == "C0011" && portCode == 'PICT')){
                    logger.logError("Light Dues is Mandatory!!")
                   
                }
             
            });
            
        }
    });*/
    
 // Tonnage dues check
   /* $scope.$watch('departureReport.tonnageDues', function(newValue, oldValue) {
        if (newValue == '') {
            var port = $scope.departureReport.port;
            var portSplit = port.split("-");
            var portCode = portSplit[1];
            if(portCode.includes("CNNGB") || portCode.includes("CNSHA") || portCode.includes("CNTAO") || portCode.includes("CNXMN") || portCode.includes("CNDCB")){
            logger.logError("Tonnage Dues is Mandatory!!")
            }
            
            
        }
    });*/
    
    
    $scope.save = function(departureReportForm) {
//        $('#add').attr('disabled',true);
        var voyage = $scope.departureReport.voyageId;
        var vessel = voyage.split("-");
        var vesselCode = vessel[0];
        //$http.post('app/vesselMaster/edit', vesselCode).success(function(result) {
        $http.post('app/operations/departurereport/editVesselMaster', vesselCode).success(function(result) {
            $scope.getVslFlag = result.isFlag;
            $scope.save2(departureReportForm);
        }).error(function(data) {
//            $('#add').attr('disabled',false);
        });
        return $scope.getVslFlag;
    };
  
  
    
    
    $scope.save2 = function(departureReportForm) {
//        $('#add').attr('disabled',true);
        var flag = $scope.departValidation();
        if (flag == true) {
            flag = $scope.robQuantityValidation($scope.departureReport);
        }
        if (flag == true) {
            var flagDateCheck = $scope.dateCheckNew($scope.departureReport);
            if(flagDateCheck == true){
			var flagDateCheckNew = $scope.dateCheckNew1($scope.departureReport);
			 if(flagDateCheckNew == true){ 
				 var fmt = "DD/MM/YYYY HH:mm";
	                var rDate = $scope.departureReport.vesselReadyForSail;
	                var pDate = $scope.departureReport.pobForSailing;
	                var uDate = $scope.departureReport.vesselUnberthed;
	                var bDate = $scope.departureReport.bospDate;

	                var mReady = moment(rDate, fmt);
	                var mPob = moment(pDate, fmt);
	                var mUnberthed = moment(uDate, fmt);
	                var mBosp = moment(bDate, fmt);

	                var seqError = "";

	                if (mPob.isBefore(mReady)) {
	                    seqError = "Validation Failed: 'Pilot on Board for Sailing' (" + pDate + ") must be equal to or later than 'Vessel Ready for Sailing' (" + rDate + ").";
	                } else if (mUnberthed.isBefore(mPob)) {
	                    seqError = "Validation Failed: 'Vessel Unberthed' (" + uDate + ") must be equal to or later than 'Pilot on Board for Sailing' (" + pDate + ").";
	                } else if (mBosp.isBefore(mUnberthed)) {
	                    seqError = "Validation Failed: 'BOSP' (" + bDate + ") must be equal to or later than 'Vessel Unberthed' (" + uDate + ").";
	                }

	                if (seqError !== "") {
	                    logger.logError(seqError);
	                    $scope.saveClick = false; // Re-enable button
	                    return; // Stop Save
	                }
                var vesselUnberthTime = new Date(moment($scope.departureReport.vesselUnberthed, "DD/MM/YYYY HH:mm").format('YYYY-MM-DD HH:mm'));
                var cospTime = new Date(moment($scope.departureReport.cosp, "DD/MM/YYYY HH:mm").format('YYYY-MM-DD HH:mm'));
                var vesselReadyForSail = new Date(moment($scope.departureReport.vesselReadyForSail, "DD/MM/YYYY HH:mm").format('YYYY-MM-DD HH:mm'));
                if (new validationService().checkFormValidity(departureReportForm)) {
//                if (!moment($scope.departureReport.departureDate, 'DD/MM/YYYY HH:mm', true).isValid()) {
//                    logger.logError("Departure Date format should be DD/MM/YYYY hh:mm");
//                    flag = false;
//                } else
                if (!moment($scope.departureReport.commencedLoading, 'DD/MM/YYYY HH:mm', true).isValid()) {
                    logger.logError("Commenced Loading  format should be DD/MM/YYYY hh:mm");
                    flag = false;
                } else if (!moment($scope.departureReport.completedLoading, 'DD/MM/YYYY HH:mm', true).isValid()) {
                    logger.logError("Completed Loading format should be DD/MM/YYYY hh:mm");
                    flag = false;
                } else if (!moment($scope.departureReport.commencedDischarge, 'DD/MM/YYYY HH:mm', true).isValid()) {
                    logger.logError("Commenced Discharge format should be DD/MM/YYYY hh:mm");
                    flag = false;
                } else if (!moment($scope.departureReport.pobForSailing, 'DD/MM/YYYY HH:mm', true).isValid()) {
                    logger.logError("P.O.B for Sailing format should be DD/MM/YYYY hh:mm");
                    flag = false;
                } else if (!moment($scope.departureReport.vesselReadyForSail, 'DD/MM/YYYY HH:mm', true).isValid()) {
                    logger.logError("Vessel Ready for Sailing format should be DD/MM/YYYY hh:mm");
                    flag = false;
                } else if (!moment($scope.departureReport.completedDischarge, 'DD/MM/YYYY HH:mm', true).isValid()) {
                    logger.logError("Completed Discharge format should be DD/MM/YYYY hh:mm");
                    flag = false;
//                } else if (!moment($scope.departureReport.cosp, 'DD/MM/YYYY HH:mm', true).isValid()) {
//                    logger.logError("Commencement of Sea Passage(COSP) format should be DD/MM/YYYY hh:mm");
//                    flag = false;
                } else if (!moment($scope.departureReport.bospDate, 'DD/MM/YYYY HH:mm', true).isValid()) {
                	logger.logError("BOSP format should be DD/MM/YYYY hh:mm");
                 	flag = false;    
                } else if (!moment($scope.departureReport.vesselUnberthed, 'DD/MM/YYYY HH:mm', true).isValid()) {
                    logger.logError("Vessel Unberthed format should be DD/MM/YYYY hh:mm");
                    flag = false;
                } else if (!moment($scope.departureReport.etaNextPort, 'DD/MM/YYYY HH:mm', true).isValid()) {
                    logger.logError("ETA Next Port format should be DD/MM/YYYY hh:mm");
                    flag = false;
                } else if ($scope.departureReport.fuelSuppliedDate != null && $scope.departureReport.fuelSuppliedDate.trim() != '' && !moment($scope.departureReport.fuelSuppliedDate, 'DD/MM/YYYY HH:mm', true).isValid()) {
                    logger.logError("Fuel Supplied Date format should be DD/MM/YYYY hh:mm");
                    flag = false;
                }
                // else if (cospTime < vesselUnberthTime == true) {
                //    logger.logError("Vessel Unberthed cannot be greater than Commencement of Sea Passage(COSP)");
                //    flag = false;
               // } 
                else if (vesselUnberthTime < vesselReadyForSail == true) {
                    logger.logError("Vessel Ready For Sailing cannot be greater than Vessel Unberthed");
                    flag = false;
                } 
                
                // ADDED BY SUNDAR FOR INCCU PORT START [INCCU port Report - Update]
                
                else if ($scope.departureReport.portCode == 'INCCU') {
                    $scope.departureReport.nsdIdleBerthDate = $('#nsd_berth_date').find(':text').val();
                    $scope.departureReport.nsdIdleUnberthDate = $('#nsd_unberth_date').find(':text').val();
                    
                    if ($scope.departureReport.nsdIdleBerthDate == null || $scope.departureReport.nsdIdleBerthDate == undefined || $scope.departureReport.nsdIdleBerthDate.trim() == '') {
                        logger.logError("NSD Idle Berth Date is Required.");
                        flag = false;
                    } else {
                        if (!moment($scope.departureReport.nsdIdleBerthDate, 'DD/MM/YYYY HH:mm', true).isValid()) {
                            logger.logError("NSD Idle Berth format should be DD/MM/YYYY hh:mm");
                            flag = false;
                        }
                    }

                    if ($scope.departureReport.nsdIdleUnberthDate == null || $scope.departureReport.nsdIdleUnberthDate == undefined || $scope.departureReport.nsdIdleUnberthDate.trim() == '') {
                        logger.logError("NSD Idle Unberth Date is Required.");
                        flag = false;
                    } else {
                        if (!moment($scope.departureReport.nsdIdleUnberthDate, 'DD/MM/YYYY HH:mm', true).isValid()) {
                            logger.logError("NSD Idle Unberth format should be DD/MM/YYYY hh:mm");
                            flag = false;
                        }
                    }
                }
            
               // END
                
                // ADDED BY SUNDAR FOR ESVGO PORT (FLA & LLA - Spain Port)
                
                else if ($scope.departureReport.portCode == 'ESVGO') {
                    $scope.departureReport.lastLineAshore = $('#last_line_ashore').find(':text').val();
                    
                    if ($scope.departureReport.lastLineAshore == null || $scope.departureReport.lastLineAshore == undefined || $scope.departureReport.lastLineAshore.trim() == '') {
                        logger.logError("Last Line Ashore Date is Required.");
                        flag = false;
                    } else {
                        if (!moment($scope.departureReport.lastLineAshore, 'DD/MM/YYYY HH:mm', true).isValid()) {
                            logger.logError("Last Line Ashore format should be DD/MM/YYYY hh:mm");
                            flag = false;
                        }
                    }
                }
            
                // END
                
                else if ($scope.departureReport.usedCranes != '' && $scope.departureReport.usedCranes > 0) {
                    for ( var crane in $scope.departureReport.craneList) {
                        if (flag) {
                            if ($scope.departureReport.craneList[crane].craneHours == '' && $scope.departureReport.craneList[crane].craneMins == '') {
                                flag = false;
                                logger.logError("Crane Hour should not empty.");
                            }
                        }
                    }
                } else if ($scope.departureReport.portCode == 'OMSOH') {
                    if ($scope.departureReport.estimateOverTime == null) {
                        flag = false;
                        logger.logError("Estimate Over Time should not be empty");
                    }
                }else if ($scope.departureReport.portCode == 'AEKLF') {
                    if ($scope.departureReport.moorBoattHrs == null || $scope.departureReport.moorBoattHrs==0 ) {
                        // ||  ($scope.departureReport.moorBoattHrs).toUpperCase()!=('Nil').toUpperCase()
                        flag = false;
                        logger.logError(" Mooring Boat hours should not be empty");
                    }
                } else if ($scope.departureReport.foSuppliedQty != '' && $scope.departureReport.foSuppliedRate != '') {
                    if($scope.departureReport.foSuppliedQty > 0){
                        if(parseFloat($scope.departureReport.foSuppliedRate) == 0){
                            flag = false;
                            logger.logError("Fuel Supplied Rate is required");
                        }
                    } 
                    else if($scope.departureReport.foSuppliedRate > 0 ){
                        if(parseFloat($scope.departureReport.foSuppliedQty) == 0){
                            flag = false;
                            logger.logError("Fuel Supplied Qty is required");
                        }
                    }
                }else if ($scope.departureReport.portCode == 'CNDCB' || $scope.departureReport.portCode == 'CNSHK') {
                    if($scope.departureReport.portCode == 'CNDCB'){
                        if($scope.departureReport.noOfPilotage == null || $scope.departureReport.noOfPilotage == undefined || $scope.departureReport.noOfPilotage == ''){
                            flag = false;
                            logger.logError("No Of Pilotage should not be empty");
                        }else if($scope.departureReport.hkgTugInTime == null || $scope.departureReport.hkgTugInTime == undefined || $scope.departureReport.hkgTugInTime == ''){
                            flag = false;
                            logger.logError("HKG Tug In Time should not be empty");
                        }else if($scope.departureReport.hkgTugOutTime == null || $scope.departureReport.hkgTugOutTime == undefined || $scope.departureReport.hkgTugOutTime == ''){
                            flag = false;
                            logger.logError("HKG Tug Out Time should not be empty");
                        }                        
                    }else if($scope.departureReport.portCode == 'CNSHK'){
                        if($scope.departureReport.noOfPilotage == null || $scope.departureReport.noOfPilotage == undefined || $scope.departureReport.noOfPilotage == '') {
                            flag = false;
                            logger.logError("No Of Pilotage should not be empty");
                        }else if($scope.departureReport.hkgTugInTime == null || $scope.departureReport.hkgTugInTime == undefined || $scope.departureReport.hkgTugInTime == ''){
                            flag = false;
                            logger.logError("HKG Tug In Time should not be empty");
                        }else if($scope.departureReport.hkgTugOutTime == null || $scope.departureReport.hkgTugOutTime == undefined || $scope.departureReport.hkgTugOutTime == ''){
                            flag = false;
                            logger.logError("HKG Tug Out Time should not be empty");
                        } 
                    }
                }else if ($scope.departureReport.portCode == 'TRALI' || $scope.departureReport.portCode == 'TRSOC' || $scope.departureReport.portCode == 'TRKMX' || $scope.departureReport.portCode == 'TRDIL' || $scope.departureReport.portCode == 'TRMPT' || $scope.departureReport.portCode == 'TRGEM' || $scope.departureReport.portCode==='TRIST' || $scope.departureReport.portCode==='TRMER') { // TRIZM to TRALI
                    if ($scope.departureReport.customsOvertimeHrsLoading == null || $scope.departureReport.customsOvertimeHrsLoading == undefined || $scope.departureReport.customsOvertimeHrsLoading == '') {
                        flag = false;
                        logger.logError("Customs Overtime Hours Loading should not be empty");
                    }
                }else if ($scope.departureReport.portCode == 'TRALI' || $scope.departureReport.portCode == 'TRSOC' || $scope.departureReport.portCode == 'TRKMX' || $scope.departureReport.portCode == 'TRDIL' || $scope.departureReport.portCode == 'TRMPT' || $scope.departureReport.portCode == 'TRGEM' || $scope.departureReport.portCode==='TRIST' || $scope.departureReport.portCode==='TRMER') { // TRIZM to TRALI
                    if ($scope.departureReport.customsOvertimeHrsDischarge == null || $scope.departureReport.customsOvertimeHrsDischarge == undefined || $scope.departureReport.customsOvertimeHrsDischarge == '') {
                        flag = false;
                        logger.logError("Customs Overtime Hours Discharge should not be empty");
                    }
                }
                

                    // ADDED BY SUNDAR FOR CICT PORT & SAGT PORT -- (ITT tariff _ JEA)

                    else if ($scope.departureReport.portCode == 'CICT' || $scope.departureReport.portCode == 'SAGT' || $scope.departureReport.portCode == 'AEJE1' || $scope.departureReport.portCode == 'AEJE2' || $scope.departureReport.portCode == 'AEJE3' || $scope.departureReport.portCode == 'AEJE4' || $scope.departureReport.portCode == 'IMICT') {
                        if ($scope.departureReport.itt20Container == null || $scope.departureReport.itt20Container == undefined || $scope.departureReport.itt20Container == '') {
                            flag = false;
                            logger.logError("ITT 20 Container should not be empty");
                        }
                    }

                    else if ($scope.departureReport.portCode == 'CICT' || $scope.departureReport.portCode == 'SAGT' || $scope.departureReport.portCode == 'AEJE1' || $scope.departureReport.portCode == 'AEJE2' || $scope.departureReport.portCode == 'AEJE3' || $scope.departureReport.portCode == 'AEJE4' || $scope.departureReport.portCode == 'IMICT') {
                        if ($scope.departureReport.itt40Container == null || $scope.departureReport.itt40Container == undefined || $scope.departureReport.itt40Container == '') {
                            flag = false;
                            logger.logError("ITT 40 Container should not be empty");
                        }
                    }

                    else if ($scope.departureReport.portCode == 'CICT') {
                        if ($scope.departureReport.itt45Container == null || $scope.departureReport.itt45Container == undefined || $scope.departureReport.itt45Container == '') {
                            flag = false;
                            logger.logError("ITT 45 Container should not be empty");
                        }
                    }
					
					// ADDED BY JAWAHIR FOR IMICT PORT (TT2500098)

					else if ($scope.departureReport.portCode == 'IMICT') {
					    if ($scope.departureReport.ittEmpty20Container == null || $scope.departureReport.ittEmpty20Container == undefined || $scope.departureReport.ittEmpty20Container == '') {
					        flag = false;
					        logger.logError("ITT Empty 20 Container should not be empty");
					    }
					}

					else if ($scope.departureReport.portCode == 'IMICT') {
					    if ($scope.departureReport.ittEmpty40Container == null || $scope.departureReport.ittEmpty40Container == undefined || $scope.departureReport.ittEmpty40Container == '') {
					        flag = false;
					        logger.logError("ITT Empty 40 Container should not be empty");
					    }
					}

                    // END
                
               // ADDED BY SUGAND
                else if ($scope.departureReport.portCode == 'KEMBA') {
                    if ($scope.departureReport.lashingUnlashingEmptyCont == null || $scope.departureReport.lashingUnlashingEmptyCont == undefined || $scope.departureReport.lashingUnlashingEmptyCont == '') {
                        flag = false;
                        logger.logError("Lashing/Unlashing Empty Container should not be empty");
                    }else if($scope.departureReport.lashingUnlashingFullCont == null || $scope.departureReport.lashingUnlashingFullCont == undefined || $scope.departureReport.lashingUnlashingFullCont == ''){
                        flag = false;
                        logger.logError("Lashing/Unlashing Full Container should not be empty");
                    }
                }
                
                // END
                
                else if ($scope.departureReport.portCode == 'THLCH') {
                    if ($scope.departureReport.dieselPrice == null) {
                        flag = false;
                        logger.logError("Diesel Price should not be empty");
                    }
                }
                
                // ADDED BY SUNDAR FOR PSA PORT (PORT TARIFF AND DEPARTURE REPORT UPDATION_PSA_BMAR-REP1)
                
                else if ($scope.departureReport.portCode == 'PSA') {
                    if ($scope.departureReport.bunkerAdjHours == null || $scope.departureReport.bunkerAdjHours == undefined || $scope.departureReport.bunkerAdjHours == '') {
                        flag = false;
                        logger.logError("Bunker Adj Hours should not be empty");
                    }
                    if ($scope.departureReport.numberOfMarineEventAlert == null || $scope.departureReport.numberOfMarineEventAlert == undefined || $scope.departureReport.numberOfMarineEventAlert == '') {
                        flag = false;
                        logger.logError("Number Of Marine Event Alert should not be empty");
                    }
                }

				// ADDED BY JAWAHIR FOR ESTTI PORT (TT2500023)

				else if ($scope.departureReport.portCode == 'ESTTI') {
				    if ($scope.departureReport.numberOfRopesUsed == null || $scope.departureReport.numberOfRopesUsed == undefined || $scope.departureReport.numberOfRopesUsed == '') {
				        flag = false;
				        logger.logError("Number of Ropes should not be empty");
				    }
				}

				// ADDED BY PRATHAP FOR LIBYA PORTS (TT2500077)

				else if ($scope.libyaPorts.includes($scope.departureReport.portCode)) {
				    if ($scope.departureReport.hatchCoverCbmM3 == null || $scope.departureReport.hatchCoverCbmM3 == undefined || $scope.departureReport.hatchCoverCbmM3 == '') {
				        flag = false;
				        logger.logError("Hatch Cover CBM M3 should not be empty");
				    }
				}
				// ADDED BY JAWAHIR FOR IDSUB PORT (TT2500047)

				else if ($scope.departureReport.portCode == 'IDSUB') {
				    if ($scope.departureReport.totalOilConsumption == null || $scope.departureReport.totalOilConsumption == undefined || $scope.departureReport.totalOilConsumption == '') {
				        flag = false;
				        logger.logError("Total Oil Consumption should not be empty");
				    }
				}
				
				// ADDED BY JAWAHIR FOR AECSP, AEKHL PORT (TT2500111)

				else if ($scope.departureReport.portCode==='AECSP' || $scope.departureReport.portCode==='AEKHL') {
				    if ($scope.departureReport.fuelPriceForMgo == null || $scope.departureReport.fuelPriceForMgo == undefined || $scope.departureReport.fuelPriceForMgo == '') {
				        flag = false;
				        logger.logError("Fuel Price for MGO should not be empty");
				    }
				}
				
				// ADDED BY JAWAHIR FOR AECSP, AEKHL PORT (TT2500111)

				else if ($scope.departureReport.portCode==='AECSP' || $scope.departureReport.portCode==='AEKHL') {
				    if ($scope.departureReport.lashingUnlashingCtnr == null || $scope.departureReport.lashingUnlashingCtnr == undefined || $scope.departureReport.lashingUnlashingCtnr == '') {
				        flag = false;
				        logger.logError("Lashing/Unlashing CTNR should not be empty");
				    }
				}
				
				// ADDED BY JAWAHIR FOR ESCSP PORT (TT2500147)

				else if ($scope.departureReport.portCode==='ESCSP') {
				    if ($scope.departureReport.noOfOvertimeHatchesShift1 == null || $scope.departureReport.noOfOvertimeHatchesShift1 == undefined || $scope.departureReport.noOfOvertimeHatchesShift1 == '') {
				        flag = false;
				        logger.logError("Number of Overtime Hatches Shift - 1 should not be empty");
				    }
				}

				else if ($scope.departureReport.portCode==='ESCSP') {
				    if ($scope.departureReport.noOfOvertimeHatchesShift2 == null || $scope.departureReport.noOfOvertimeHatchesShift2 == undefined || $scope.departureReport.noOfOvertimeHatchesShift2 == '') {
				        flag = false;
				        logger.logError("Number of Overtime Hatches Shift - 2 should not be empty");
				    }
				}

				else if ($scope.departureReport.portCode==='ESCSP') {
				    if ($scope.departureReport.noOfOvertimeHatchesShift3 == null || $scope.departureReport.noOfOvertimeHatchesShift3 == undefined || $scope.departureReport.noOfOvertimeHatchesShift3 == '') {
				        flag = false;
				        logger.logError("Number of Overtime Hatches Shift - 3 should not be empty");
				    }
				}

				else if ($scope.departureReport.portCode==='ESCSP') {
				    if ($scope.departureReport.noOfOvertimeHatchesShift4 == null || $scope.departureReport.noOfOvertimeHatchesShift4 == undefined || $scope.departureReport.noOfOvertimeHatchesShift4 == '') {
				        flag = false;
				        logger.logError("Number of Overtime Hatches Shift - 4 should not be empty");
				    }
				}

				// ADDED BY JAWAHIR FOR EGSUZ PORT (TT2500044)

				else if ($scope.departureReport.portCode == 'EGSUZ') {
				    if ($scope.departureReport.snct == null || $scope.departureReport.scnt == undefined || $scope.departureReport.scnt == '') {
				        flag = false;
				        logger.logError("SCNT should not be empty");
				    }
				}

				// ADDED BY JAWAHIR FOR EGSUZ PORT (TT2500044)

				else if ($scope.departureReport.portCode == 'EGSUZ') {
				    if ($scope.departureReport.sdrRate == null || $scope.departureReport.sdrRate == undefined || $scope.departureReport.sdrRate == '') {
				        flag = false;
				        logger.logError("SDR RATE should not be empty");
				    }
				}

				// ADDED BY JAWAHIR FOR EGSUZ PORT (TT2500044)

				else if ($scope.departureReport.portCode == 'EGSUZ') {
				    if ($scope.departureReport.tiresOnDeck == null || $scope.departureReport.tiresOnDeck == undefined || $scope.departureReport.tiresOnDeck == '') {
				        flag = false;
				        logger.logError("Tires On Deck should not be empty");
				    }
				}
                
                // ADDED BY SUNDAR FOR CITPL PORT (Lashing / Unlashing - CITPL) && (Lashing and Unlashing charges at YEADE port)
                
                else if ($scope.departureReport.portCode == 'CITPL' || $scope.departureReport.portCode == 'YEADE') {
                    if ($scope.departureReport.lashingUnlashing == null || $scope.departureReport.lashingUnlashing == undefined || $scope.departureReport.lashingUnlashing == '') {
                        flag = false;
                        logger.logError("Lashing/Unlashing should not be empty");
                    }
                }
                
                // ADDED BY SUNDAR FOR CHINA PORTS (Pilotage -China)
                
                else if ($scope.departureReport.portCode == 'CNSHA') {
                    if ($scope.departureReport.nmOverTenMiles == null || $scope.departureReport.nmOverTenMiles == undefined || $scope.departureReport.nmOverTenMiles == '') {
                        flag = false;
                        logger.logError("NM Over 10 Miles should not be empty");
                    }
                    if ($scope.departureReport.shorePowerUsage == null || $scope.departureReport.shorePowerUsage == undefined || $scope.departureReport.shorePowerUsage == '') {
                        flag = false;
                        logger.logError("Shore Power Usage should not be empty");
                    }
                }
                
               // ADDED BY SUNDAR FOR OMSOH PORT (Port Tariff - OMSOH)
                
                else if ($scope.departureReport.portCode == 'OMSOH') {
                    if ($scope.departureReport.craneOtHours == null || $scope.departureReport.craneOtHours == undefined || $scope.departureReport.craneOtHours == '') {
                        flag = false;
                        logger.logError("Crane OT Hours should not be empty");
                    }
                }
                
                // ADDED BY SUNDAR FOR EGSUZ PORT (Suez canal transit / Dardanelles / Lashing & Unlashing / MIsc cost)
                 
                 else if ($scope.departureReport.portCode == 'EGSUZ') {
                     if ($scope.departureReport.suezCanalTransitCharges == null || $scope.departureReport.suezCanalTransitCharges == undefined || $scope.departureReport.suezCanalTransitCharges == '') {
                         flag = false;
                         logger.logError("Suez Canal Transit Charges should not be empty");
                     }
                 }
                
                // ADDED BY SUNDAR FOR EGPSE & EGPSD PORT (PORT TARIFF UPDATION _ EGPSE,EGPSD,EGALI,EGALY & EGDAM)
                 
                 else if ($scope.departureReport.portCode == 'EGPSE' || $scope.departureReport.portCode == 'EGPSD') {
                     if ($scope.departureReport.motorBoatUsedDays == null || $scope.departureReport.motorBoatUsedDays == undefined || $scope.departureReport.motorBoatUsedDays == '') {
                         flag = false;
                         logger.logError("Motor Boat Used Days should not be empty");
                     }
                 }
                
                 // ADDED BY SUNDAR FOR IDJKT PORT (SHIP GARBAGE COST AT IDJKT)
                 
                 else if ($scope.departureReport.portCode == 'IDJKT') {
                     if ($scope.departureReport.shipGarbageVolume == null || $scope.departureReport.shipGarbageVolume == undefined || $scope.departureReport.shipGarbageVolume == '') {
                         flag = false;
                         logger.logError("Ship Garbage Volume (In Metric Cubes) should not be empty");
                     }
                 }
                
                // ADDED BY SUNDAR FOR YEHOD PORT (PORT TARIFF UPDATION _YEHOD) && (PORT TARIFF - UPDATION)
                 
                 else if ($scope.departureReport.portCode == 'YEHOD') {
                     if ($scope.departureReport.lashingUnlashingContainerCountOnHoliday == null || $scope.departureReport.lashingUnlashingContainerCountOnHoliday == undefined || $scope.departureReport.lashingUnlashingContainerCountOnHoliday == '') {
                         flag = false;
                         logger.logError("Lashing Unlashing Container Count On Holiday should not be empty");
                     }
                     if ($scope.departureReport.lashingUnlashingContainerCountAfterMidNight == null || $scope.departureReport.lashingUnlashingContainerCountAfterMidNight == undefined || $scope.departureReport.lashingUnlashingContainerCountAfterMidNight == '') {
                         flag = false;
                         logger.logError("Lashing Unlashing Container Count After MidNight should not be empty");
                     }
                     if ($scope.departureReport.reHatchCover == null || $scope.departureReport.reHatchCover == undefined || $scope.departureReport.reHatchCover == '') {
                         flag = false;
                         logger.logError("Re Hatch Cover should not be empty");
                     }
                     if ($scope.departureReport.hatchCoverMovesDuringTheHoliday == null || $scope.departureReport.hatchCoverMovesDuringTheHoliday == undefined || $scope.departureReport.hatchCoverMovesDuringTheHoliday == '') {
                         flag = false;
                         logger.logError("Hatch Cover Moves During The Holiday should not be empty");
                     }
                     if ($scope.departureReport.hatchCoverMovesAfterMidNight == null || $scope.departureReport.hatchCoverMovesAfterMidNight == undefined || $scope.departureReport.hatchCoverMovesAfterMidNight == '') {
                         flag = false;
                         logger.logError("Hatch Cover Moves After MidNight should not be empty");
                     }
                 }
                
                // ADDED BY SUNDAR FOR MOROCCO PORTS (Morocco PORT Tariff) -- (PORT TARIFF _ MAAGA)
                
                else if ($scope.departureReport.portCode == 'MAROC' || $scope.departureReport.portCode == 'MASOM' || $scope.departureReport.portCode == 'MAAGA') {
                    if ($scope.departureReport.noOfWatchman == null || $scope.departureReport.noOfWatchman == undefined || $scope.departureReport.noOfWatchman == '') {
                        flag = false;
                        logger.logError("No Of Watchman should not be empty");
                    }
                }
                
                else if ($scope.departureReport.portCode == 'MAROC' || $scope.departureReport.portCode == 'MASOM' || $scope.departureReport.portCode == 'MAAGA') {
                    if ($scope.departureReport.noOfShift == null || $scope.departureReport.noOfShift == undefined || $scope.departureReport.noOfShift == '') {
                        flag = false;
                        logger.logError("No Of Shift should not be empty");
                    }
                }
                
                else if ($scope.departureReport.portCode == 'MAAGA') {
                    if ($scope.departureReport.departureSpeedBoatHrs == null || $scope.departureReport.departureSpeedBoatHrs == undefined || $scope.departureReport.departureSpeedBoatHrs == '') {
                        flag = false;
                        logger.logError("Departure Speed Boat Hrs should not be empty");
                    }
                }
                
                // ADDED BY SUNDAR FOR TZDAR PORT (GANG OVERTIME _TZDAR PORT_WITH EFFECTIVE FROM 01.04.2024)
                
                else if ($scope.departureReport.portCode == 'TZDAR') {
                    if ($scope.departureReport.noOfGangsUsed == null || $scope.departureReport.noOfGangsUsed == undefined || $scope.departureReport.noOfGangsUsed == '') {
                        flag = false;
                        logger.logError("No Of Gangs Used should not be empty");
                    }
                }
                
                // END
                
                // ADDED BY SUGAND
                else if ($scope.departureReport.portCode == 'KEMBA') {
                    if ($scope.departureReport.lashingUnlashingEmptyCont == null || $scope.departureReport.lashingUnlashingEmptyCont == undefined || $scope.departureReport.lashingUnlashingEmptyCont == '') {
                        flag = false;
                        logger.logError("Lashing/Unlashing Empty Container should not be empty");
                    }else if($scope.departureReport.lashingUnlashingFullCont == null || $scope.departureReport.lashingUnlashingFullCont == undefined || $scope.departureReport.lashingUnlashingFullCont == ''){
                        flag = false;
                        logger.logError("Lashing/Unlashing Full Container should not be empty");
                    }
                }
                
                // END
                
                else if ($scope.departureReport.lsMgoQty != '' && $scope.departureReport.lsMgoRate != '') {
                    if($scope.departureReport.lsMgoQty > 0){
                        if(parseFloat($scope.departureReport.lsMgoRate) == 0){
                            flag = false;
                            logger.logError("LSMGO Rate is required");
                        }
                    } 
                    else if($scope.departureReport.lsMgoRate > 0 ){
                        if(parseFloat($scope.departureReport.lsMgoQty) == 0){
                            flag = false;
                            logger.logError("LSMGO Qty is required");
                        }
                    }
                }
                else if ($scope.departureReport.vlsFoQty != '' && $scope.departureReport.vlsFoRate != '') {
                    if($scope.departureReport.vlsFoQty > 0){
                        if(parseFloat($scope.departureReport.vlsFoRate) == 0){
                            flag = false;
                            logger.logError("VLSFO Rate is required");
                        }
                    } 
                    else if($scope.departureReport.vlsFoRate > 0 ){
                        if(parseFloat($scope.departureReport.vlsFoQty) == 0){
                            flag = false;
                            logger.logError("VLSFO Qty is required");
                        }
                    }
                }
                
                else {
                    var mgoCheck=false;
                    var vlsfoCheck=false;

                    for ( var index in $scope.departureReport.bunkerTypeList) {
                        if ($scope.departureReport.bunkerTypeList[index].bunkerId == 'BT012') {
                            var quantity = $scope.departureReport.bunkerTypeList[index].bunkerDeparture;
                            if (quantity < 15) {
                               // logger.logError("Bunker Fuel Quantity should not less than 15MT.");
//                                flag = false;
                            }else{
                                vlsfoCheck= true;
                                flag = true;
                                break;
                            }
                        }
                        if ($scope.departureReport.bunkerTypeList[index].bunkerId == 'BT010') {
                            var quantity = $scope.departureReport.bunkerTypeList[index].bunkerDeparture;
                            if (quantity < 15) {
                                //logger.logError("Bunker Fuel Quantity should not less than 15MT.");
//                                flag = false;
                            }
                            else{
                              
                                 mgoCheck= true;
                                 flag = true;
                                 break;
                                }
                        }
                    }
                    
                    if(!mgoCheck && !vlsfoCheck){
                        
//                        logger.logError("Bunker Fuel Quantity should not less than 15MT.");
//                        flag = false;
                        
                    }
                }
                if(flag){
                    if($scope.getVslFlag == "J"){
                        if(parseFloat($scope.departureReport.foSuppliedQty)>0 && parseFloat($scope.departureReport.foSuppliedRate)>0
                                && $scope.departureReport.fuelSuppliedDate  != null && $scope.departureReport.fuelSuppliedDate != ''){
                            flag=true;
                        }else if(parseFloat($scope.departureReport.foSuppliedQty)==0){
                            flag=true;
                        }else{
                            console.log("GET FLAG=> "+$scope.getVslFlag);
                                if($scope.departureReport.foSuppliedRate == null || parseFloat($scope.departureReport.foSuppliedRate) == 0){
                                    flag=false;
                                    logger.logError("FO Supplied Rate must be greater than 0");
                                }else if($scope.departureReport.fuelSuppliedDate == null || $scope.departureReport.fuelSuppliedDate == ''){
                                    flag=false;
                                    logger.logError("Fuel Supplied Date is required");
                                }
                        }
                    }else{
                        if(parseFloat($scope.departureReport.foSuppliedQty)>0 && parseFloat($scope.departureReport.foSuppliedRate)>0){
                            flag=true;
                        }else if(parseFloat($scope.departureReport.foSuppliedQty)==0){
                            flag=true;
                        }
                    }
                }
                if(flag){
                    if($scope.getVslFlag == "J"){
                        if(parseFloat($scope.departureReport.goSuppliedQty)>0 && parseFloat($scope.departureReport.goSuppliedRate)>0
                                && $scope.departureReport.fuelSuppliedDate  != null && $scope.departureReport.fuelSuppliedDate != ''){
                            flag=true;
                        }else if(parseFloat($scope.departureReport.goSuppliedQty)==0){
                            flag=true;
                        }else{
                                if($scope.departureReport.goSuppliedRate == null || parseFloat($scope.departureReport.goSuppliedRate) == 0){
                                    flag=false;
                                    logger.logError("GO Supplied Rate must be greater than 0");
                                }else if($scope.departureReport.fuelSuppliedDate == null || $scope.departureReport.fuelSuppliedDate == ''){
                                    flag=false;
                                    logger.logError("Fuel Supplied Date is required");
                                }
                        }
                    }else{
                        if(parseFloat($scope.departureReport.goSuppliedQty)>0 && parseFloat($scope.departureReport.goSuppliedRate)>0){
                            flag=true;
                        }else if(parseFloat($scope.departureReport.goSuppliedQty)==0){
                            flag=true;
                        }
                    }
                }
                if ($scope.departureReport.tonnageDues == '' || $scope.departureReport.tonnageDues == null) {
                    var port = $scope.departureReport.port;
                    var portSplit = port.split("-");
                    var portCode = portSplit[1];
                    if(portCode.includes("CNNGB") || portCode.includes("CNSHA") || portCode.includes("CNTAO") || portCode.includes("CNXMN") || portCode.includes("CNDCB") 
                    		|| portCode.includes("CNTSN") || portCode.includes("CNHUA") || portCode.includes("CNSHK") || portCode.includes("CNTAG") || portCode.includes("CNNSA")){
                        logger.logError("Tonnage Dues is Mandatory!!");
                        flag == false;
                    }else{
                        flag == true;
                    }
                }
                if (flag == true && $scope.saveClick==false) {
                    
                 // light dues
                    /*var activestatus = $scope.departureReport.activeStatus;
                    if(activestatus=='N'){
                    var port = $scope.departureReport.port;
                    var portSplit = port.split("-");
                    var portCode = portSplit[1];
                    $http.post('app/operations/departurereport/getCompany', portCode).success(function(data) {                  
                        console.log(data);
                        var company = data.companyId;
                        if(company == "C0017" || (company == "C0011" && portCode == 'PICT')){
                            logger.logError("Light Dues is Mandatory!!")
                           
                        }
                     
                    });
                    } else {*/
                    
                    if($scope.departureReport.tuesCheck == null){
                        if ($scope.departureReport.port!='' && $scope.departureReport.port!=undefined)
                        {
                        var port = $scope.departureReport.port;
                        var portSplit = port.split("-");
                        var portCode = portSplit[1].trim();
                        //get Company by port
                     
                            $http.post('app/operations/departurereport/getCompany', portCode).success(function(data) {                  
                                console.log(data);
                                var company = data.companyId;
                                if(company == "C0017" || (company == "C0011" && (portCode == 'PICT' || portCode == 'KGTL')) || (portCode == 'MYPKL' || portCode == 'MYPKG')){
                                    logger.logError("LightDues is Mandatory!!");
                                
                                }else{
                                    $scope.saveClick=true;
                                   /* var flagCompletedCommencementLoading = $scope.completedCommencementLoadingValidation($scope.departureReport);
                                    if(flagCompletedCommencementLoading == true){*/
                                        /*var flagCompletedCommencementDeparture = $scope.completedCommencementDepartureValidation($scope.departureReport);
                                        if(flagCompletedCommencementDeparture == true){*/
                                     var flagCommencementLoading = $scope.pilotAwaywithcommenLoadingDate($scope.departureReport);
                                			if(flagCommencementLoading == true){
                                            var flagPreviousDepartureDate = $scope.previousDepartureDate($scope.departureReport);
                                            if(flagPreviousDepartureDate == true){
	                                          var vesselreadyLoading = $scope.vesselreadyLoadingValidation($scope.departureReport);
                                                if(vesselreadyLoading == true){
	                                            /*var vesselreadydiscLoading = $scope.vesselreadydischLoadingValidation($scope.departureReport);
                                                 if(vesselreadydiscLoading == true){*/
                                                     var remarkscheck = true;
                                                     if($scope.departureReport.miscelList.length>0){
                                                     for(var i = 0; i<$scope.departureReport.miscelList.length; i++){
                                                      //   if($scope.departureReport.miscelList[i].description.includes("others")){
                                                             if($scope.departureReport.miscelList[i].remarks != null && $scope.departureReport.miscelList[i].remarks != '' && $scope.departureReport.miscelList[i].remarks != undefined){
                                                                 
                                                             }else{
                                                                 logger.logError(+i+1+"-Please Enter Remarks");
                                                                 $scope.saveClick=false;
                                                                 remarkscheck = false;
                                                             } 
                                                       //  }
                                                         
                                                     }
                                                 }
                                                 if(remarkscheck == true){
	
													 $scope.departureReport.tugsMand = $scope.tugsMand;
	
                                                     $http.post('app/operations/departurereport/save', $scope.departureReport).success(function(result) {
                                                         if (result.success == false) {
                                                             $scope.saveClick=false;
                                                             // logger.logError("Please try again later.");
//                                                             $('#add').attr('disabled',false);
                                                         } else {
                                                             
                                                             result.departureId = result.getDepartureId;
                                                             result.departureDetailId = result.departureDesDetailId;
                                                             $scope.pathFile = false;
                                                             
                                                             if ($scope.files.length > 0) {
                                                                 if($scope.files != ""){
                                                                             angular.forEach($scope.files, function(files, index) {
                                                                                 if($scope.pathFile){
                                                                                     $scope.pathFile = true;
                                                                                 }
                                                                                 var frmData = new FormData();
                                                                                 frmData.append("file", files.file);
                                                                                 frmData.append("departureId", result.departureId);
                                                                                 frmData.append("departureDetailId", result.departureDetailId);
                                                                                 frmData.append("description", files.description);
                                                                                 frmData.append("fileIndex", files.index);
                                                                                 frmData.append("pathFile", $scope.pathFile);
                                                                                 $.ajax({
                                                                                     type : "POST",
                                                                                     url :  "app/operations/departurereport/miscUploadfile",
                                                                                     data : frmData,
                                                                                     contentType : false,
                                                                                     processData : false,
                                                                                     success : function(result) {    
                                                                                         console.log("imagePath",result);
                                                                                         $scope.csaLogo.push(result.fullPath);
                                                                                         //$scope.csaLogo.push(result.fileName);
                                                                                         console.log($scope.csaLogo);
                                                                                         if (result.success) {
                                                                                             
                                                                                         } else {
                                                                                             logger.logError("Fail to Upload");
                                                                                         }
                                                                                     
                                                                                     }
                                                                                 
                                                                                 }); 
                                                                                 
                                                                                 if(!$scope.pathFile){
                                                                                     $scope.pathFile = true;
                                                                                 }
                                                                             });
                                                                            
                                                                 }else{
                                                                     logger.logError("Upload file should not empty");
                                                                 } 
                                                                }
                                                             
                                                             $scope.saveClick=false;
                                                             logger.logSuccess("Vessel Departure Report for Voyage - " + $scope.departureReport.voyageId + " Port - " + $scope.departureReport.port + " saved successfully.");
                                                            $scope.cancel();
                                                         }
                                                      });
                                                 }    
                                                
                                                 /*.error(function(data) {
                                                    console.log("data" + data);
//                                                    $('#add').attr('disabled',false);
                                                });*/
                                                 /*}
                                                  else{
                                                  //$scope.departureReport.completedDischarge = '';
                                                  logger.logError("VesselReadyForSail should be greater than Completed Discharge");
                                                  $scope.saveClick=false;
                                                  }*/
                                                }
                                                  else{
                                                  //$scope.departureReport.completedLoading = '';
                                                  logger.logError("VesselReadyForSail should be greater than Completed Loading");
                                                  $scope.saveClick=false;
                                                  }
                                            }else{
                                                logger.logError('Departure date & Time should be greater than Arrival date & Time!!');
                                                //$scope.departureReport.departureDate=''; 
                                                $scope.saveClick=false;
                                            }
                                            
                                            }else{
                                            logger.logError('Commenced Loading date & Time should be greater than Arrival Pilot Away date & Time!!');
                                            //$scope.departureReport.departureDate=''; 
                                            $scope.saveClick=false;
                                        }
                                        
                                        /*}else{
                                            //$scope.departureReport.completedDischarge= '';
                                            logger.logError("completedDischarge should be greater than commencedDischarge");
                                            $scope.saveClick=false;
                                        }*/
                                    /*}else{
                                        //$scope.departureReport.completedLoading = '';
                                        logger.logError("completedLoading should be greater than commencedLoading");
                                        $scope.saveClick=false;
                                    }*/
                                }
                            });
                            
                        }
                
                    }else{

                        $scope.saveClick=true;
                       /* var flagCompletedCommencementLoading = $scope.completedCommencementLoadingValidation($scope.departureReport);
                        if(flagCompletedCommencementLoading == true){*/
                            /*var flagCompletedCommencementDeparture = $scope.completedCommencementDepartureValidation($scope.departureReport);
                            if(flagCompletedCommencementDeparture == true){*/
                            var flagCommencementLoading = $scope.pilotAwaywithcommenLoadingDate($scope.departureReport);
                                if(flagCommencementLoading == true){
                                var flagPreviousDepartureDate = $scope.previousDepartureDate($scope.departureReport);
                                if(flagPreviousDepartureDate == true){
	                                 var vesselreadyLoading = $scope.vesselreadyLoadingValidation($scope.departureReport);
                                    if(vesselreadyLoading == true){
										/*var vesselreadydiscLoading = $scope.vesselreadydischLoadingValidation($scope.departureReport);
                                                 if(vesselreadydiscLoading == true){*/
                                                     var remarkscheck = true;
                                                     for(var i = 0; i<$scope.departureReport.miscelList.length; i++){
                                                        // if($scope.departureReport.miscelList[i].description.includes("others")){
                                                             if($scope.departureReport.miscelList[i].remarks != null && $scope.departureReport.miscelList[i].remarks != '' && $scope.departureReport.miscelList[i].remarks != undefined){
//                                                               
                                                             }else{
                                                                 logger.logError(+i+1+"-Please Enter Remarks");
                                                                 $scope.saveClick=false;
                                                                 remarkscheck = false;
                                                             } 
                                                       //  }
                                                         
                                                     }
                                                 if(remarkscheck == true){ 
														 
														 $scope.departureReport.tugsMand = $scope.tugsMand;
														 
                                    $http.post('app/operations/departurereport/save', $scope.departureReport).success(function(result) {
                                        if (result.success == false) {
                                            $scope.saveClick=false;
                                            // logger.logError("Please try again later.");
//                                            $('#add').attr('disabled',false);
                                        } else {
                                            
                                            result.departureId = result.getDepartureId;
                                            result.departureDetailId = result.departureDesDetailId;
                                            $scope.pathFile = false;
                                            
                                            if ($scope.files.length > 0) {
                                                if($scope.files != ""){
                                                            angular.forEach($scope.files, function(files, index) {
                                                                if($scope.pathFile){
                                                                    $scope.pathFile = true;
                                                                }
                                                                var frmData = new FormData();
                                                                frmData.append("file", files.file);
                                                                frmData.append("departureId", result.departureId);
                                                                frmData.append("departureDetailId", result.departureDetailId);
                                                                frmData.append("description", files.description);
                                                                frmData.append("fileIndex", files.index);
                                                                frmData.append("pathFile", $scope.pathFile);
                                                                $.ajax({
                                                                    type : "POST",
                                                                    url :  "app/operations/departurereport/miscUploadfile",
                                                                    data : frmData,
                                                                    contentType : false,
                                                                    processData : false,
                                                                    success : function(result) {    
                                                                        console.log("imagePath",result);
                                                                        $scope.csaLogo.push(result.fullPath);
                                                                        //$scope.csaLogo.push(result.fileName);
                                                                        console.log($scope.csaLogo);
                                                                        if (result.success) {
                                                                            
                                                                        } else {
                                                                            logger.logError("Fail to Upload");
                                                                        }
                                                                    
                                                                    }
                                                                
                                                                }); 
                                                                
                                                                if(!$scope.pathFile){
                                                                    $scope.pathFile = true;
                                                                }
                                                            });
                                                           
                                                }else{
                                                    logger.logError("Upload file should not empty");
                                                } 
                                               }
                                            
                                            $scope.saveClick=false;
                                            logger.logSuccess("Vessel Departure Report for Voyage - " + $scope.departureReport.voyageId + " Port - " + $scope.departureReport.port + " saved successfully.");
                                           $scope.cancel();
                                        }
                                     });
                                  }
                                     /*.error(function(data) {
                                        console.log("data" + data);
//                                        $('#add').attr('disabled',false);
                                    });*/
                                    /*}
                                                  else{
                                                  //$scope.departureReport.completedDischarge = '';
                                                  logger.logError("VesselReadyForSail should be greater than Completed Discharge");
                                                  $scope.saveClick=false;
                                                  }*/
                                    }
                                    else{
                                        //$scope.departureReport.vesselReadyForSail = '';
                                        logger.logError("VesselReadyForSail should be greater than Completed Loading");
                                        $scope.saveClick=false;
                                    }
                                }else{
                                    logger.logError('Departure date & Time should be greater than Arrival date & Time!!');
                                    //$scope.departureReport.departureDate=''; 
                                    $scope.saveClick=false;
                                }
                                }else{
                                            logger.logError('Commenced Loading date & Time should be greater than Arrival Pilot Away date & Time!!');
                                            //$scope.departureReport.departureDate=''; 
                                            $scope.saveClick=false;
                                        }
                              
                            /*}else{
                                //$scope.departureReport.completedDischarge= '';
                                logger.logError("completedDischarge should be greater than commencedDischarge");
                                $scope.saveClick=false;
                            }*/
                       /* }else{
                            //$scope.departureReport.completedLoading = '';
                            logger.logError("completedLoading should be greater than commencedLoading");
                            $scope.saveClick=false;
                        }*/
                    }
                    
                    
                    /*}*/
                }
            } else {
//                $('#add').attr('disabled',false);
                toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew(departureReportForm.$validationSummary), 555000, 'trustedHtml');
            }
            
          }
        }else{
            logger.logError('Please check Vessel Unberthed, Departure Timings & ETA of Next Port Timings');
//          logger.logError($scope.dateErrorMsg);
        }
        }
//        else{
//            $('#add').attr('disabled',false);
//        }
       // logger.logError($scope.dateErrorMsg);
        
    };
    
 //ADDED BY GOKUL
    
//    $scope.upload = function() {
//        if ($scope.files.length > 0) {
//   if($scope.files != ""){
//               angular.forEach($scope.files, function(files, index) {
//                   var frmData = new FormData();
//                   frmData.append("file", files);
//                   //frmData.append("data", $stateParams.assessment_id);
//                   $.ajax({
//                       type : "POST",
//                       url :  "app/operations/departurereport/miscUploadfile",
//                       data : frmData,
//                       contentType : false,
//                       processData : false,
//                       success : function(result) {    
//                           console.log("imagePath",result);
//                           $scope.csaLogo.push(result.fullPath);
//                           //$scope.csaLogo.push(result.fileName);
//                           console.log($scope.csaLogo);
//                           if (result.success) {
//                               
//                           } else {
//                               logger.logError("Fail to Upload");
//                           }
//                       
//                       }
//                   
//                   }); 
//               });
//              
//   }else{
//       logger.logError("Upload file should not empty");
//   } 
//  }
// }
 
 //END  
    
    $scope.update = function(departureReportForm) {
//        $('#update').attr('disabled',true);
        var voyage = $scope.departureReport.voyageId;
        var vessel = voyage.split("-");
        var vesselCode = vessel[0];
        //$http.post('app/vesselMaster/edit', vesselCode).success(function(result) {
        $http.post('app/operations/departurereport/editVesselMaster', vesselCode).success(function(result) {
            $scope.getVslFlag = result.isFlag;
            $scope.update2(departureReportForm);
        }).error(function(data) {
//            $('#update').attr('disabled',false);
        });
        return $scope.getVslFlag;
    };
    
    
    $scope.update2 = function(departureReportForm) {   
//        $('#update').attr('disabled',true);
        var flag = $scope.departValidation();
        if (flag == true) {
            flag = $scope.robQuantityValidation($scope.departureReport);
        }
            if (flag == true) {
              var flagDateCheck = $scope.dateCheckNew($scope.departureReport);
              if(flagDateCheck == true){ 
			 var flagDateCheckNew = $scope.dateCheckNew1($scope.departureReport);
			 if(flagDateCheckNew == true){ 
				 var fmt = "DD/MM/YYYY HH:mm";
	                var rDate = $scope.departureReport.vesselReadyForSail;
	                var pDate = $scope.departureReport.pobForSailing;
	                var uDate = $scope.departureReport.vesselUnberthed;
	                var bDate = $scope.departureReport.bospDate;

	                var mReady = moment(rDate, fmt);
	                var mPob = moment(pDate, fmt);
	                var mUnberthed = moment(uDate, fmt);
	                var mBosp = moment(bDate, fmt);

	                var seqError = "";

	                if (mPob.isBefore(mReady)) {
	                    seqError = "Validation Failed: 'Pilot on Board for Sailing' (" + pDate + ") must be equal to or later than 'Vessel Ready for Sailing' (" + rDate + ").";
	                } else if (mUnberthed.isBefore(mPob)) {
	                    seqError = "Validation Failed: 'Vessel Unberthed' (" + uDate + ") must be equal to or later than 'Pilot on Board for Sailing' (" + pDate + ").";
	                } else if (mBosp.isBefore(mUnberthed)) {
	                    seqError = "Validation Failed: 'BOSP' (" + bDate + ") must be equal to or later than 'Vessel Unberthed' (" + uDate + ").";
	                }

	                if (seqError !== "") {
	                    logger.logError(seqError);
	                    $scope.saveClick = false; // Re-enable button
	                    return; // Stop Update
	                }
            var vesselUnberthTime = new Date(moment($scope.departureReport.vesselUnberthed, "DD/MM/YYYY HH:mm").format('YYYY-MM-DD HH:mm'));
            var cospTime = new Date(moment($scope.departureReport.cosp, "DD/MM/YYYY HH:mm").format('YYYY-MM-DD HH:mm'));
            var vesselReadyForSail = new Date(moment($scope.departureReport.vesselReadyForSail, "DD/MM/YYYY HH:mm").format('YYYY-MM-DD HH:mm'));
            if (new validationService().checkFormValidity(departureReportForm)) {
//            if (!moment($scope.departureReport.departureDate, 'DD/MM/YYYY HH:mm', true).isValid()) {
//                logger.logError("Departure Date format should be DD/MM/YYYY hh:mm");
//                flag = false;
//            } else
            if (!moment($scope.departureReport.commencedLoading, 'DD/MM/YYYY HH:mm', true).isValid()) {
                logger.logError("Commenced Loading  format should be DD/MM/YYYY hh:mm");
                flag = false;
            } else if (!moment($scope.departureReport.completedLoading, 'DD/MM/YYYY HH:mm', true).isValid()) {
                logger.logError("Completed Loading format should be DD/MM/YYYY hh:mm");
                flag = false;
            } else if (!moment($scope.departureReport.commencedDischarge, 'DD/MM/YYYY HH:mm', true).isValid()) {
                logger.logError("Commenced Discharge format should be DD/MM/YYYY hh:mm");
                flag = false;
            } else if (!moment($scope.departureReport.pobForSailing, 'DD/MM/YYYY HH:mm', true).isValid()) {
                logger.logError("P.O.B for Sailing format should be DD/MM/YYYY hh:mm");
                flag = false;
            } else if (!moment($scope.departureReport.vesselReadyForSail, 'DD/MM/YYYY HH:mm', true).isValid()) {
                logger.logError("Vessel Ready for Sailing format should be DD/MM/YYYY hh:mm");
                flag = false;
            } else if (!moment($scope.departureReport.completedDischarge, 'DD/MM/YYYY HH:mm', true).isValid()) {
                logger.logError("Completed Discharge format should be DD/MM/YYYY hh:mm");
                flag = false;
//            } else if (!moment($scope.departureReport.cosp, 'DD/MM/YYYY HH:mm', true).isValid()) {
//                logger.logError("Commencement of Sea Passage(COSP) format should be DD/MM/YYYY hh:mm");
//                flag = false;
            } else if (!moment($scope.departureReport.bospDate, 'DD/MM/YYYY HH:mm', true).isValid()) {
                logger.logError("BOSP format should be DD/MM/YYYY hh:mm");
                flag = false;
            } else if (!moment($scope.departureReport.vesselUnberthed, 'DD/MM/YYYY HH:mm', true).isValid()) {
                logger.logError("Vessel Unberthed format should be DD/MM/YYYY hh:mm");
                flag = false;
            } else if (!moment($scope.departureReport.etaNextPort, 'DD/MM/YYYY HH:mm', true).isValid()) {
                logger.logError("ETA Next Port format should be DD/MM/YYYY hh:mm");
                flag = false;
            } else if ($scope.departureReport.fuelSuppliedDate != null && $scope.departureReport.fuelSuppliedDate.trim() != '' && !moment($scope.departureReport.fuelSuppliedDate, 'DD/MM/YYYY HH:mm', true).isValid()) {
                logger.logError("Fuel Supplied Date format should be DD/MM/YYYY hh:mm");
                flag = false;
            }
            // else if (cospTime < vesselUnberthTime == true) {
             //   logger.logError("Vessel Unberthed cannot be greater than Commencement of Sea Passage(COSP)");
              //  flag = false;
            //} 
            else if (vesselUnberthTime < vesselReadyForSail == true) {
                logger.logError("Vessel Ready For Sailing cannot be greater than Vessel Unberthed");
                flag = false;
            } 
            
            // ADDED BY SUNDAR FOR INCCU PORT START [INCCU port Report - Update]
            
            else if ($scope.departureReport.portCode == 'INCCU') {
                $scope.departureReport.nsdIdleBerthDate = $('#nsd_berth_date').find(':text').val();
                $scope.departureReport.nsdIdleUnberthDate = $('#nsd_unberth_date').find(':text').val();
                
                if ($scope.departureReport.nsdIdleBerthDate == null || $scope.departureReport.nsdIdleBerthDate == undefined || $scope.departureReport.nsdIdleBerthDate.trim() == '') {
                    logger.logError("NSD Idle Berth Date is Required.");
                    flag = false;
                } else {
                    if (!moment($scope.departureReport.nsdIdleBerthDate, 'DD/MM/YYYY HH:mm', true).isValid()) {
                        logger.logError("NSD Idle Berth format should be DD/MM/YYYY hh:mm");
                        flag = false;
                    }
                }

                if ($scope.departureReport.nsdIdleUnberthDate == null || $scope.departureReport.nsdIdleUnberthDate == undefined || $scope.departureReport.nsdIdleUnberthDate.trim() == '') {
                    logger.logError("NSD Idle Unberth Date is Required.");
                    flag = false;
                } else {
                    if (!moment($scope.departureReport.nsdIdleUnberthDate, 'DD/MM/YYYY HH:mm', true).isValid()) {
                        logger.logError("NSD Idle Unberth format should be DD/MM/YYYY hh:mm");
                        flag = false;
                    }
                }
            }
        
           // END
            
            // ADDED BY SUNDAR FOR ESVGO PORT (FLA & LLA - Spain Port)
            
            else if ($scope.departureReport.portCode == 'ESVGO') {
                $scope.departureReport.lastLineAshore = $('#last_line_ashore').find(':text').val();
                
                if ($scope.departureReport.lastLineAshore == null || $scope.departureReport.lastLineAshore == undefined || $scope.departureReport.lastLineAshore.trim() == '') {
                    logger.logError("Last Line Ashore Date is Required.");
                    flag = false;
                } else {
                    if (!moment($scope.departureReport.lastLineAshore, 'DD/MM/YYYY HH:mm', true).isValid()) {
                        logger.logError("Last Line Ashore format should be DD/MM/YYYY hh:mm");
                        flag = false;
                    }
                }
            }
        
            // END
            
            else if ($scope.departureReport.usedCranes != '' && $scope.departureReport.usedCranes > 0) {
                for ( var crane in $scope.departureReport.craneList) {
                    if (flag) {
                        if ($scope.departureReport.craneList[crane].craneHours == '' && $scope.departureReport.craneList[crane].craneMins == '') {
                            flag = false;
                            logger.logError("Crane Hour should not empty.");
                        }
                    }
                }
            } else if ($scope.departureReport.portCode == 'OMSOH') {
                if ($scope.departureReport.estimateOverTime == null) {
                    flag = false;
                    logger.logError("Estimate Over Time should not be empty");
                }
            }else if ($scope.departureReport.portCode == 'AEKLF') {
                if ($scope.departureReport.moorBoattHrs == null || $scope.departureReport.moorBoattHrs==0) {
                    // ||  ($scope.departureReport.moorBoattHrs).toUpperCase()!=('Nil').toUpperCase()
                    flag = false;
                    logger.logError(" Mooring Boat hours should not be empty");
                }
            } else if ($scope.departureReport.portCode == 'CNTAG') {
                if ($scope.departureReport.pilotageRiverHrs == null || $scope.departureReport.pilotageSeaHrs== '' || $scope.departureReport.pilotageRiverHrs == '' 
                    || $scope.departureReport.pilotageSeaHrs==null) {
                    // ||  ($scope.departureReport.moorBoattHrs).toUpperCase()!=('Nil').toUpperCase()
                    flag = false;
                    logger.logError(" Pilotage River hours or Pilotage Sea hours should not be empty");
                }
            }  
            
           else {
                var mgoCheck=false;
                var vlsfoCheck=false;

                for ( var index in $scope.departureReport.bunkerTypeList) {
                    if ($scope.departureReport.bunkerTypeList[index].bunkerId == 'BT012') {
                        var quantity = $scope.departureReport.bunkerTypeList[index].bunkerDeparture;
                        if (quantity < 15) {
                           // logger.logError("Bunker Fuel Quantity should not less than 15MT.");
//                            flag = false;
                        }else{
                            vlsfoCheck= true;
                            flag = true;
                            break;
                        }
                    }
                    if ($scope.departureReport.bunkerTypeList[index].bunkerId == 'BT010') {
                        var quantity = $scope.departureReport.bunkerTypeList[index].bunkerDeparture;
                        if (quantity < 15) {
                            //logger.logError("Bunker Fuel Quantity should not less than 15MT.");
//                            flag = false;
                        }
                        else{
                          
                             mgoCheck= true;
                             flag = true;
                             break;
                            }
                    }
                }
                
                if(!mgoCheck && !vlsfoCheck){
                    
//                    logger.logError("Bunker Fuel Quantity should not less than 15MT.");
//                    flag = false;
                    
                }
            }
            if(flag){
                if($scope.getVslFlag == "J"){
                    if(parseFloat($scope.departureReport.foSuppliedQty)>0 && parseFloat($scope.departureReport.foSuppliedRate)>0
                            && $scope.departureReport.fuelSuppliedDate  != null && $scope.departureReport.fuelSuppliedDate != ''){
                        flag=true;
                    }else if(parseFloat($scope.departureReport.foSuppliedQty)==0){
                        flag=true;
                    }else{
                        console.log("GET FLAG=> "+$scope.getVslFlag);
                        if($scope.getVslFlag == "J"){
                            if($scope.departureReport.foSuppliedRate == null || parseFloat($scope.departureReport.foSuppliedRate) == 0){
                                flag=false;
                                logger.logError("FO Supplied Rate must be greater than 0");
                            }else if($scope.departureReport.fuelSuppliedDate == null || $scope.departureReport.fuelSuppliedDate == ''){
                                flag=false;
                                logger.logError("Fuel Supplied Date is required");
                            }
                        }                   
                    }
                }else{
                    if(parseFloat($scope.departureReport.foSuppliedQty)>0 && parseFloat($scope.departureReport.foSuppliedRate)>0){
                        flag=true;
                    }else if(parseFloat($scope.departureReport.foSuppliedQty)==0){
                        flag=true;
                    }
                }
                
            }
            if(flag){
                if($scope.getVslFlag == "J"){
                    if(parseFloat($scope.departureReport.goSuppliedQty)>0 && parseFloat($scope.departureReport.goSuppliedRate)>0
                            && $scope.departureReport.fuelSuppliedDate  != null && $scope.departureReport.fuelSuppliedDate != ''){
                        flag=true;
                    }else if(parseFloat($scope.departureReport.goSuppliedQty)==0){
                        flag=true;
                    }else{
                        if($scope.getVslFlag == "J"){
                            if($scope.departureReport.goSuppliedRate == null || parseFloat($scope.departureReport.goSuppliedRate) == 0){
                                flag=false;
                                logger.logError("GO Supplied Rate must be greater than 0");
                            }else if($scope.departureReport.fuelSuppliedDate == null || $scope.departureReport.fuelSuppliedDate == ''){
                                flag=false;
                                logger.logError("Fuel Supplied Date is required");
                            }
                        }
                    }
                }else{
                    if(parseFloat($scope.departureReport.goSuppliedQty)>0 && parseFloat($scope.departureReport.goSuppliedRate)>0){
                        flag=true;
                    }else if(parseFloat($scope.departureReport.goSuppliedQty)==0){
                        flag=true;
                    }
                }
            }
            if ($scope.departureReport.tonnageDues == '' || $scope.departureReport.tonnageDues == null) {
                var port = $scope.departureReport.port;
                var portSplit = port.split("-");
                var portCode = portSplit[1];
                if(portCode.includes("CNNGB") || portCode.includes("CNSHA") || portCode.includes("CNTAO") || portCode.includes("CNXMN") || portCode.includes("CNDCB")
                		|| portCode.includes("CNTSN") || portCode.includes("CNHUA") || portCode.includes("CNSHK") || portCode.includes("CNTAG") || portCode.includes("CNNSA")){
                    logger.logError("Tonnage Dues is Mandatory!!");
                    flag == false;
                }else{
                    flag == true;
                }
            }
            if (flag == true && $scope.saveClick==false) {
                //light dues

                if($scope.departureReport.tuesCheck == null){
                    if ($scope.departureReport.port!='' && $scope.departureReport.port!=undefined)
                    {
                    var port = $scope.departureReport.port;
                    var portSplit = port.split("-");
                    var portCode = portSplit[1].trim();

                    //var portCode = portSplit[1];
                    //get Company by port
                 
                        $http.post('app/operations/departurereport/getCompany', portCode).success(function(data) {                  
                            console.log(data);
                            var company = data.companyId;
                            if(company == "C0017" || (company == "C0011" && (portCode == 'PICT' || portCode == 'KGTL')) || (portCode == 'MYPKL' || portCode == 'MYPKG')){
                                logger.logError("LightDues is Mandatory!!");
                               
                            
                            }else{
                                $scope.saveClick=true;
                                /*var flagCompletedCommencementLoading = $scope.completedCommencementLoadingValidation($scope.departureReport);
                                if(flagCompletedCommencementLoading == true){*/
                             var flagCommencementLoading = $scope.pilotAwaywithcommenLoadingDate($scope.departureReport);
                                if(flagCommencementLoading == true){
                                        var flagPreviousDepartureDate = $scope.previousDepartureDate($scope.departureReport);
                                        if(flagPreviousDepartureDate == true){
											var vesselreadyLoading = $scope.vesselreadyLoadingValidation($scope.departureReport);
                                            if(vesselreadyLoading == true){
												/*var vesselreadydiscLoading = $scope.vesselreadydischLoadingValidation($scope.departureReport);
                                                 if(vesselreadydiscLoading == true){*/
                                                     var remarkscheck = true;
                                                     for(var i = 0; i<$scope.departureReport.miscelList.length; i++){
                                                       //  if($scope.departureReport.miscelList[i].description.includes("others")){
                                                             if($scope.departureReport.miscelList[i].remarks != null && $scope.departureReport.miscelList[i].remarks != '' && $scope.departureReport.miscelList[i].remarks != undefined){
                                                                     
                                                             }else{
                                                                 logger.logError(+i+1+"-Please Enter Remarks");
                                                                 $scope.saveClick=false;
                                                                 remarkscheck = false;
                                                             } 
                                                       //  }
                                                         
                                                     }
                                                 if(remarkscheck == true){
                                            $http.post('app/operations/departurereport/update', $scope.departureReport).success(function(result) {
                                                if (result.success == false) {
//                                             $('#update').attr('disabled',false);
                                                    $scope.saveClick=false;
                                                    logger.logError("Please try again later.");
                                                } else {
                                                    
                                                    result.departureId = $scope.departureReport.departureId;
                                                    result.departureDetailId = result.departureDesDetailId;
                                                    $scope.pathFile = false;
                                                    
                                                    if ($scope.files.length > 0) {
                                                        if($scope.files != ""){
                                                                    angular.forEach($scope.files, function(files, index) {
                                                                        if($scope.pathFile){
                                                                            $scope.pathFile = true;
                                                                        }
                                                                        var frmData = new FormData();
                                                                        frmData.append("file", files.file);
                                                                        frmData.append("departureId", result.departureId);
                                                                        frmData.append("departureDetailId", result.departureDetailId);
                                                                        frmData.append("description", files.description);
                                                                        frmData.append("fileIndex", files.index);
                                                                        frmData.append("pathFile", $scope.pathFile);
                                                                        $.ajax({
                                                                            type : "POST",
                                                                            url :  "app/operations/departurereport/miscUploadfile",
                                                                            data : frmData,
                                                                            contentType : false,
                                                                            processData : false,
                                                                            success : function(result) {    
                                                                                console.log("imagePath",result);
                                                                                $scope.cLogo.push(result.fullPath);
                                                                                //$scope.cssaaLogo.push(result.fileName);
                                                                                console.log($scope.csaLogo);
                                                                                if (result.success) {
                                                                                    
                                                                                } else {
                                                                                    logger.logError("Fail to Upload");
                                                                                }
                                                                            
                                                                            }
                                                                        
                                                                        }); 
                                                                        
                                                                        if(!$scope.pathFile){
                                                                            $scope.pathFile = true;
                                                                        }
                                                                    });
                                                                   
                                                        }else{
                                                            logger.logError("Upload file should not empty");
                                                        } 
                                                       }
                                                    
                                                    $scope.saveClick=false;
                                                    logger.logSuccess("Vessel Departure Report for Voyage - " + $scope.departureReport.voyageId + " Port - " + $scope.departureReport.port + " updated successfully.");
                                                    $scope.cancel();
                                                }
                                            });
                                        }   
                                     /*.error(function(data) {
                                         console.log("data" + data);
                                         
                                     });*/
                                    /* }
                                                  else{
                                                  //$scope.departureReport.completedDischarge = '';
                                                  logger.logError("VesselReadyForSail should be greater than Completed Discharge");
                                                  $scope.saveClick=false;
                                                  }*/
                                     }
                                       else{
                                        //$scope.departureReport.vesselReadyForSail = '';
                                        logger.logError("VesselReadyForSail should be greater than Completed Loading");
                                        $scope.saveClick=false;
                                     }
                                        }else{
                                            logger.logError('Departure date & Time should be greater than Arrival date & Time!!');
                                            //$scope.departureReport.departureDate=''; 
                                            $scope.saveClick=false;
                                        }
                                      }else{
                                            logger.logError('Commenced Loading date & Time should be greater than Arrival Pilot Away date & Time!!');
                                            //$scope.departureReport.departureDate=''; 
                                            $scope.saveClick=false;
                                        }
                                       
                                   /* }else{
                                        //$scope.departureReport.completedDischarge= '';
                                        logger.logError("completedDischarge should be greater than commencedDischarge");
                                        $scope.saveClick=false;
                                    }*/
                                /*}else{
                                    //$scope.departureReport.completedLoading = '';
                                    logger.logError("completedLoading should be greater than commencedLoading");
                                    $scope.saveClick=false;
                                }*/
                             }
                        });
                        }
                }else{
                    
                        $scope.saveClick=true;
                        /*var flagCompletedCommencementLoading = $scope.completedCommencementLoadingValidation($scope.departureReport);
                        if(flagCompletedCommencementLoading == true){*/
                              
							  var flagCommencementLoading = $scope.pilotAwaywithcommenLoadingDate($scope.departureReport);
                                if(flagCommencementLoading == true){
                                var flagPreviousDepartureDate = $scope.previousDepartureDate($scope.departureReport);
                                if(flagPreviousDepartureDate == true){
									var vesselreadyLoading = $scope.vesselreadyLoadingValidation($scope.departureReport);
                                    if(vesselreadyLoading == true){
                                    /*var vesselreadydiscLoading = $scope.vesselreadydischLoadingValidation($scope.departureReport);
                                                 if(vesselreadydiscLoading == true){*/
                                                     var remarkscheck = true;
                                                     for(var i = 0; i<$scope.departureReport.miscelList.length; i++){
                                                        // if($scope.departureReport.miscelList[i].description.includes("others")){
                                                             if($scope.departureReport.miscelList[i].remarks != null && $scope.departureReport.miscelList[i].remarks != '' && $scope.departureReport.miscelList[i].remarks != undefined){
                                                                  
                                                             }else{
                                                                 logger.logError(+i+1+"-Please Enter Remarks");
                                                                 $scope.saveClick=false;
                                                                 remarkscheck = false;
                                                             } 
                                                       //  }
                                                         
                                                     }
                                                 if(remarkscheck == true){
                                    $http.post('app/operations/departurereport/update', $scope.departureReport).success(function(result) {
                                        if (result.success == false) {
//                                            $('#update').attr('disabled',false);
                                            $scope.saveClick=false;
                                            logger.logError("Please try again later.");
                                        } else {
                                            
                                            result.departureId = $scope.departureReport.departureId;
                                            result.departureDetailId = result.departureDesDetailId;
                                            $scope.isFile = false;
                                            
                                            if ($scope.files.length > 0) {
                                                if($scope.files != ""){
                                                            angular.forEach($scope.files, function(files, index) {
                                                                if($scope.isFile){
                                                                    $scope.isFile = true;
                                                                }
                                                                var frmData = new FormData();
                                                                frmData.append("file", files.file);
                                                                frmData.append("departureId", result.departureId);
                                                                frmData.append("departureDetailId", result.departureDetailId);
                                                                frmData.append("description", files.description);
                                                                frmData.append("fileIndex", files.index);
                                                                frmData.append("isFile", $scope.isFile);
                                                                $.ajax({
                                                                    type : "POST",
                                                                    url :  "app/operations/departurereport/miscUploadfile",
                                                                    data : frmData,
                                                                    contentType : false,
                                                                    processData : false,
                                                                    success : function(result) {    
                                                                        console.log("imagePath",result);
                                                                        $scope.cLogo.push(result.fullPath);
                                                                        //$scope.cssaaLogo.push(result.fileName);
                                                                        console.log($scope.csaLogo);
                                                                        if (result.success) {
                                                                            
                                                                        } else {
                                                                            logger.logError("Fail to Upload");
                                                                        }
                                                                    
                                                                    }
                                                                
                                                                }); 
                                                                
                                                                if(!$scope.isFile){
                                                                    $scope.isFile = true;
                                                                }
                                                            });
                                                           
                                                }else{
                                                    logger.logError("Upload file should not empty");
                                                } 
                                               }
                                            
                                            $scope.saveClick=false;
                                            logger.logSuccess("Vessel Departure Report for Voyage - " + $scope.departureReport.voyageId + " Port - " + $scope.departureReport.port + " updated successfully.");
                                            $scope.cancel();
                                        }
                                    })
                                 }
                                    /*.error(function(data) {
                                        console.log("data" + data);
                                        
                                    });*/
			                          /*   }else{
			                            //$scope.departureReport.completedLoading = '';
			                            logger.logError("completedLoading should be greater than commencedLoading");
			                            $scope.saveClick=false;
			                        }*/
                                    }
                                  else{
                                        //$scope.departureReport.vesselReadyForSail = '';
                                        logger.logError("VesselReadyForSail should be greater than Completed Loading");
                                        $scope.saveClick=false;
                                    }
                                }else{
                                    logger.logError('Departure date & Time should be greater than Arrival date & Time!!');
                                    //$scope.departureReport.departureDate=''; 
                                    $scope.saveClick=false;
                                }
                            }else{
                                //$scope.departureReport.completedDischarge= '';
                                logger.logError("Commenced Loading date & Time should be greater than Arrival Pilot Away date & Time!!");
                                $scope.saveClick=false;
                            }  
                        /*}else{
                            //$scope.departureReport.completedLoading = '';
                            logger.logError("completedLoading should be greater than commencedLoading");
                            $scope.saveClick=false;
                        }*/
                   }
                            
                }
            }else {
//                $('#update').attr('disabled',false);
                toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew(departureReportForm.$validationSummary), 555000, 'trustedHtml');
            }
            
            }
            
            
                }else{
                    logger.logError('Please check Vessel Unberthed, Departure Timings & ETA of Next Port Timings');
//                      logger.logError($scope.dateErrorMsg);
                    }
        }
            else{
                toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew(departureReportForm.$validationSummary), 5000, 'trustedHtml');
            }
    };

    $scope.cancel = function() {
        $state.go('app.operations.vesselreport.departurereport');
    }
    $scope.$watch('departureReport.usedCranes', function(newValue, oldValue) {
        var craneList = $scope.departureReport.craneList;
        if (newValue != undefined) {
            var diffValue = 0;
            if ((oldValue == undefined || oldValue == 0) && newValue > 0) {
                diffValue = newValue;
            } else if (newValue > oldValue) {
                diffValue = newValue - oldValue;
            } else if (newValue < oldValue) {
                diffValue = newValue - oldValue;
            }
            if (diffValue >= 0) {
                for (var index = 0; index < diffValue; index++) {
                    var crane = {
                        slNo : craneList.length + 1,
                        craneHours : '',
                        craneMins : '',
                        statushour :false,
                        statusmin  :false
                    }
                    if (newValue > $scope.departureReport.craneList.length) {
                        craneList.push(crane);
                    }
                }
            } else {
                for (var index = diffValue; index < 0; index++) {
                    craneList.pop();
                }
            }
            if ($scope.departureReport.craneList != undefined) {
                for (var i = 0; i < $scope.departureReport.craneList.length; i++) {
                    $scope.$watchCollection('[departureReport.craneList[' + i + '].craneHours,departureReport.craneList[' + i + '].craneMins]', function(newVal, oldVal) {
                        $scope.calculateTotalCraneHrs();
                        $scope.calculateTotalMoves();
                    });
                }
            }
        }
    });
    $scope.$watch('departureReport.totalMoves', function(newValue, oldValue) {
        $scope.calculateTotalMoves();
    });
    var qCount = 0;
    $scope.$watchCollection('[departureReport.foConsumpionQty, departureReport.foSuppliedQty]', function(newValue, oldValue) {
        var foSuppliedQty = parseFloat($scope.departureReport.foSuppliedQty);
        var foConsumptionQty = parseFloat($scope.departureReport.foConsumpionQty);
        if($scope.departureReport.foSuppliedQty  == null || $scope.departureReport.foSuppliedQty == ''){
            foSuppliedQty = 0;
        }
        if($scope.departureReport.foConsumpionQty  == null || $scope.departureReport.foConsumpionQty == ''){
            foConsumptionQty = 0;
        }
        for(var index in $scope.departureReport.bunkerTypeList){
            if($scope.departureReport.bunkerTypeList[index].bunkerId == 'BT001'){
                var bunkerFuelQuantity = parseFloat($scope.departureReport.bunkerTypeList[index].robArrival)+foSuppliedQty-foConsumptionQty;
               if($scope.isEdit == false || qCount > 1){
                   $scope.departureReport.bunkerTypeList[index].bunkerDeparture = bunkerFuelQuantity;
               }
                break;
            }
        }
        qCount++;
    }); 
    /*$scope.$watchCollection('[departureReport.goConsumptionQty, departureReport.goSuppliedQty]', function(newValue, oldValue) {
        var goSuppliedQty = parseFloat($scope.departureReport.goSuppliedQty);
        var goConsumptionQty = parseFloat($scope.departureReport.goConsumptionQty);
        if($scope.departureReport.goSuppliedQty  == null || $scope.departureReport.goSuppliedQty == ''){
            goSuppliedQty = 0;
        }
        if($scope.departureReport.goConsumptionQty  == null || $scope.departureReport.goConsumptionQty == ''){
            goConsumptionQty = 0;
        }
        for(var index in $scope.departureReport.bunkerTypeList){
            if($scope.departureReport.bunkerTypeList[index].bunkerId == 'BT002'){
                var bunkerGoQuantity = parseFloat($scope.departureReport.bunkerTypeList[index].robArrival)+goSuppliedQty-goConsumptionQty;
                $scope.departureReport.bunkerTypeList[index].bunkerDeparture = bunkerGoQuantity;
                break;
            }
        }
    });*/
    $scope.calculateTotalCraneHrs = function() {
        var totalMinutes = 0;
        for ( var crane in $scope.departureReport.craneList) {
            if ($scope.departureReport.craneList[crane].craneHours != '' || $scope.departureReport.craneList[crane].craneMins != '') {
                var hour = 0;
                if ($scope.departureReport.craneList[crane].craneHours != '') {
                    hour = parseInt($scope.departureReport.craneList[crane].craneHours);
                }
                var minute = 0;
                if ($scope.departureReport.craneList[crane].craneMins != '') {
                    minute = parseInt($scope.departureReport.craneList[crane].craneMins);
                }
                totalMinutes = totalMinutes + (hour * 60) + minute;
            }
        }
        if (totalMinutes > 0) {
            var hour = parseInt(totalMinutes / 60);
            var min = totalMinutes % 60;
            if (('' + min).length == 0) {
                min = '00';
            } else if (('' + min).length == 1) {
                min = '0' + min;
            }
            if (('' + hour).length == 0) {
                hour = '00';
            } else if (('' + hour).length == 1) {
                hour = '0' + hour;
            }
            $scope.departureReport.totalCraneWrkHrs = hour + ':' + min;
        } else {
            $scope.departureReport.totalCraneWrkHrs = '00:00';
        }
    };
    $scope.calculateTotalMoves = function() {
        if ($scope.departureReport.totalCraneWrkHrs != undefined && $scope.departureReport.totalCraneWrkHrs != '' && $scope.departureReport.totalMoves > 0) {
            var totalMinutes = 0;
            var totalHours = 0;
            var time = $scope.departureReport.totalCraneWrkHrs.split(':');
            var hour = parseInt(time[0]);
            var minute = parseInt(time[1]);
//            totalMinutes = totalMinutes + (hour * 60) + minute;
            totalHours = totalHours + hour + (minute / 60);
            if (totalMinutes > 0) {
//                var value = $scope.departureReport.totalMoves / totalMinutes;
                var value = $scope.departureReport.totalMoves / totalHours;
                $scope.departureReport.netProductvity = Math.round(value * 100) / 100;
            }
        }
    }
    $scope.$watch('departureReport.hatchCoverMoves', function(newValue, oldValue) {
        if (newValue != null && newValue != '') {
            $scope.departureReport.totalHatchCoverMoves = parseInt(newValue) * 2;
            $scope.departureReport.hatchCoverMoves = parseInt(newValue) ;
        } else {
            $scope.departureReport.totalHatchCoverMoves = '';
        }
    });
    
    
    $scope.$watch('departureReport.gearBox', function(newValue, oldValue) {
        if (newValue != null && newValue != '') {
            $scope.departureReport.gearBox = parseInt(newValue) ;
        }
    });
    
    $scope.$watch('departureReport.gearBox20', function(newValue, oldValue) {
        if (newValue != null && newValue != '') {
            $scope.departureReport.gearBox20 = parseInt(newValue) ;
        }
    });
    
    $scope.$watch('departureReport.gearBox40', function(newValue, oldValue) {
        if (newValue != null && newValue != '') {
            $scope.departureReport.gearBox40 = parseInt(newValue) ;
        }
    });
    

    // ADDED BY SUNDAR FOR VALIDATIONS

    $scope.dateCheckNew = function(departureReport) {
        var flag = true;
        if (departureReport.company == 'C0001') {
            if (departureReport.vesselUnberthed != null && departureReport.bospDate != null && departureReport.etaNextPort != null && departureReport.vesselUnberthed != undefined && departureReport.departureDate != undefined && departureReport.etaNextPort != undefined && departureReport.vesselUnberthed != '' && departureReport.departureDate != '' && departureReport.etaNextPort != '') {
                var vslUnberthed = moment(departureReport.vesselUnberthed, "DD/MM/YYYY HH:mm");
                var bospDate = moment(departureReport.departureDate, "DD/MM/YYYY HH:mm");
                var eta = moment(departureReport.etaNextPort, "DD/MM/YYYY HH:mm");
                if (vslUnberthed.isSameOrBefore(bospDate) && depDate.isBefore(eta)) {
                    flag = true;
                } else {
                    flag = false;
                }
            }
        }
        return flag;
    }
    
    // ADDED BY VIJAY 
    $scope.dateCheckNew1 = function(departureReport) {
		var flag = true;
		if (departureReport.company == 'C0001') {
			if (departureReport.commencedLoading != null && departureReport.completedLoading != null && departureReport.commencedDischarge != null && departureReport.completedDischarge != null && departureReport.vesselReadyForSail != null && departureReport.pobForSailing != null && departureReport.vesselUnberthed != null && departureReport.bosp != null 
				&& departureReport.commencedLoading != undefined && departureReport.completedLoading != undefined && departureReport.commencedDischarge != undefined && departureReport.completedDischarge != undefined && departureReport.vesselReadyForSail != undefined && departureReport.pobForSailing != undefined && departureReport.vesselUnberthed != undefined && departureReport.bosp != undefined 
				&& departureReport.commencedLoading != '' && departureReport.completedLoading != '' && departureReport.commencedDischarge != '' && departureReport.completedDischarge != '' && departureReport.vesselReadyForSail != '' && departureReport.pobForSailing != '' && departureReport.vesselUnberthed != '' && departureReport.bosp != '' ) {
				var commLoad = moment(departureReport.commencedLoading, "DD/MM/YYYY HH:mm");
				var compLoad = moment(departureReport.completedLoading, "DD/MM/YYYY HH:mm");
				var commDis = moment(departureReport.commencedDischarge, "DD/MM/YYYY HH:mm");
				var compDis = moment(departureReport.completedDischarge,"DD/MM/YYYY HH:mm")
				var vesselreadySail = moment(departureReport.vesselReadyForSail, "DD/MM/YYYY HH:mm");
				var pobSail = moment(departureReport.pobForSailing, "DD/MM/YYYY HH:mm");
				var vslUnberth = moment(departureReport.vesselUnberthed, "DD/MM/YYYY HH:mm");
				var cosp = moment(departureReport.cosp, "DD/MM/YYYY HH:mm");
				var depDate = moment(departureReport.departureDate, "DD/MM/YYYY HH:mm");
  				
				
				
				
				if (commLoad.isBefore(compLoad)) {
					if (commDis.isBefore(compDis)) {
						if (compDis.isBefore(vesselreadySail)) {
							if (!vesselreadySail.isAfter(pobSail)) {
								if (!pobSail.isAfter(vslUnberth)) {
									if (!vslUnberth.isAfter(cosp)) {
										if (!cosp.isAfter(depDate)) {
//											flag = true;
										 }else {
//										    flag = false;
//										   /*$scope.arrivalReport.pilotAway = '';*/
//										   logger.logError("COSP should be lesser than or equal to Departure Date");
									    } 
									} else {
//										flag = false;
//										/*$scope.arrivalReport.pilotAway = '';*/
//										logger.logError("Vessel Unberthed should be lesser than or equal to COSP");
									}
								} else {
									flag = false;
									/*$scope.arrivalReport.birthedOnDate = '';*/
									logger.logError("P.O.B for Sailing should be lesser than or equal to Vessel Unberthed");
								}
							} else {
								flag = false;
								/*$scope.arrivalReport.pilotOnBoardDate = '';*/
								logger.logError("Vessel Ready For Sailing should be lesser than or equal to P.O.B for Sailing");
							}
						} else {
							flag = false;
							/*$scope.arrivalReport.pilotStationDate = '';*/
							logger.logError("Completed Discharge should be lesser than Vessel Ready For Sailing");
						}
					} else {
						flag = false;
						/*$scope.arrivalReport.anchoredDate = '';*/
						logger.logError("Commenced Discharge should be lesser than Completed Discharge");
					}

				} else {
					flag = false;
					/*$scope.arrivalReport.harbourDate = '';*/
					logger.logError("Commenced Loading should be lesser than Completed Loading");
				}
			}
		}
		return flag;
	}

    $scope.previousDepartureDate = function(departureReport) {
        var flag = true;
        if (departureReport.company == 'C0001') {
            if (departureReport.departureDate != undefined && departureReport.departureDate != null && departureReport.departureDate != '') {
                $http.post('app/operations/departurereport/checkArrival', $scope.departureReport).success(function(departureReportResultBean) {
                    if (departureReportResultBean.success == true) {
                        flag = true;
                    } else {
                        flag = false;
                    }
                }).error(function(data) {
                });
            }
        }
        return flag;
    }
    
    // check the pilot away date with departure commenced loading BY VIJAY  
    $scope.pilotAwaywithcommenLoadingDate = function (departureReport) {
    var flag = true;
    if (departureReport.commencedLoading !== undefined && departureReport.commencedLoading !== null && departureReport.commencedLoading !== '') {
        var frmData = new FormData();
        frmData.append("port", $scope.departureReport.port);
        frmData.append("voyage", $scope.departureReport.voyageId);
        frmData.append("commeDate", $scope.departureReport.commencedLoading);
        console.log("frmData:::::::::");
        console.log(frmData);
        $.ajax({
            type: "POST",
            url: "app/operations/departurereport/checkCommencedLoad",
            data: frmData,
            contentType: false,
            processData: false,
            async: false,
            success: function (result) {
                if (result.success == true) {
                    flag = true;
                } else {
                    flag = false;
                }
            }
        });
    }
    return flag;
};

    
    
    
 /*  $scope.pilotAwaywithcommenLoadingDate = function (departureReport) {
    if (departureReport.company === 'C0001' && departureReport.commencedLoading !== undefined && departureReport.commencedLoading !== null && departureReport.commencedLoading !== '') {
        return $http.post('app/operations/departurereport/checkCommencedLoad', $scope.departureReport)
            .then(function (departureReportResultBean) {
                if (departureReportResultBean.data.success) {
                     return true;
                } else {
                     return false;
                }
            })
            .catch(function (error) {
                 console.error('Error:', error);
                return false;
            });
    } else {
         return true;
    }
};*/


    $scope.completedCommencementDepartureValidation = function(departureReport) {
        var flag = true;
        if (departureReport.commencedDischarge != '' && departureReport.completedDischarge != '') {
            var fromDateTime = departureReport.commencedDischarge;
            var toDateTime = departureReport.completedDischarge;
            var fDarray = fromDateTime.split(" ");
            var fromDate = fDarray[0];
            var startTime = fDarray[1];
            var tDarray = toDateTime.split(" ");
            var toDate = tDarray[0];
            var endTime = tDarray[1];
            fromDate = fromDate.split("/");
            fromDate = fromDate[2] + "," + fromDate[1] + "," + fromDate[0];
            var fromDT = new Date(fromDate + " " + startTime);
            toDate = toDate.split("/");
            toDate = toDate[2] + "," + toDate[1] + "," + toDate[0];
            var toDT = new Date(toDate + " " + endTime);
            if (fromDT >= toDT) {
                flag = false;
            }
        }
        return flag;
    }

    $scope.completedCommencementLoadingValidation = function(departureReport) {
        var flag = true;
        if (departureReport.commencedLoading != '' && departureReport.completedLoading != '') {
            var fromDateTime = departureReport.commencedLoading;
            var toDateTime = departureReport.completedLoading;
            var fDarray = fromDateTime.split(" ");
            var fromDate = fDarray[0];
            var startTime = fDarray[1];
            var tDarray = toDateTime.split(" ");
            var toDate = tDarray[0];
            var endTime = tDarray[1];
            fromDate = fromDate.split("/");
            fromDate = fromDate[2] + "," + fromDate[1] + "," + fromDate[0];
            var fromDT = new Date(fromDate + " " + startTime);
            toDate = toDate.split("/");
            toDate = toDate[2] + "," + toDate[1] + "," + toDate[0];
            var toDT = new Date(toDate + " " + endTime);
            if (fromDT >= toDT) {
                flag = false;
            }
        }
        return flag;
    }

    // END
    
    //added new validation kavashkar 
     $scope.vesselreadyLoadingValidation = function(departureReport) {
        var flag = true;
        if (departureReport.completedLoading != '' && departureReport.vesselReadyForSail != '') {
            var fromDateTime = departureReport.completedLoading;
            var toDateTime = departureReport.vesselReadyForSail;
            var fDarray = fromDateTime.split(" ");
            var fromDate = fDarray[0];
            var startTime = fDarray[1];
            var tDarray = toDateTime.split(" ");
            var toDate = tDarray[0];
            var endTime = tDarray[1];
            fromDate = fromDate.split("/");
            fromDate = fromDate[2] + "," + fromDate[1] + "," + fromDate[0];
            var fromDT = new Date(fromDate + " " + startTime);
            toDate = toDate.split("/");
            toDate = toDate[2] + "," + toDate[1] + "," + toDate[0];
            var toDT = new Date(toDate + " " + endTime);
            if (fromDT >= toDT) {
                flag = false;
            }
        }
        return flag;
    }
    
     $scope.vesselreadydischLoadingValidation = function(departureReport) {
        var flag = true;
        if (departureReport.completedDischarge != '' && departureReport.vesselReadyForSail != '') {
            var fromDateTime = departureReport.completedDischarge;
            var toDateTime = departureReport.vesselReadyForSail;
            var fDarray = fromDateTime.split(" ");
            var fromDate = fDarray[0];
            var startTime = fDarray[1];
            var tDarray = toDateTime.split(" ");
            var toDate = tDarray[0];
            var endTime = tDarray[1];
            fromDate = fromDate.split("/");
            fromDate = fromDate[2] + "," + fromDate[1] + "," + fromDate[0];
            var fromDT = new Date(fromDate + " " + startTime);
            toDate = toDate.split("/");
            toDate = toDate[2] + "," + toDate[1] + "," + toDate[0];
            var toDT = new Date(toDate + " " + endTime);
            if (fromDT >= toDT) {
                flag = false;
            }
        }
        return flag;
    }
    
    $scope.departValidation = function(){
        var flag = true;
        $scope.departureReport.departureDate = $('#depart_date').find(':text').val();
        $scope.departureReport.commencedLoading = $('#comm_loading').find(':text').val();
        $scope.departureReport.completedLoading = $('#comp_loading').find(':text').val();
        $scope.departureReport.commencedDischarge = $('#comm_disc').find(':text').val();
        $scope.departureReport.pobForSailing = $('#pob_sail').find(':text').val();
        $scope.departureReport.vesselReadyForSail = $('#ready_sail').find(':text').val();
        $scope.departureReport.completedDischarge = $('#comp_disc').find(':text').val();
        $scope.departureReport.cosp = $('#cosp').find(':text').val();
        $scope.departureReport.bospDate = $('#bosp_dt').find(':text').val();
        $scope.departureReport.vesselUnberthed = $('#vsl_unberthed').find(':text').val();
        $scope.departureReport.etaNextPort = $('#eta_next_port').find(':text').val();
        $scope.departureReport.fuelSuppliedDate = $('#fuel_supp_date').find(':text').val();
        $scope.departureReport.bospDate = $('#bosp_dt').find(':text').val();
        if($scope.departureReport.commencedDischarge == null || $scope.departureReport.commencedDischarge == undefined || $scope.departureReport.commencedDischarge.trim()==''){
            logger.logError("Commenced Discharge is Required.");
            flag = false;
        }else if($scope.departureReport.completedDischarge == null || $scope.departureReport.completedDischarge == undefined || $scope.departureReport.completedDischarge.trim()==''){
            logger.logError("Completed  Discharge is Required.");
            flag = false;
        }else if($scope.departureReport.commencedLoading == null || $scope.departureReport.commencedLoading == undefined || $scope.departureReport.commencedLoading.trim()==''){
            logger.logError("Commenced Loading is Required.");
            flag = false;
        }else if($scope.departureReport.completedLoading == null || $scope.departureReport.completedLoading == undefined || $scope.departureReport.completedLoading.trim()==''){
            logger.logError("Completed Loading is Required.");
            flag = false;
        }else if($scope.departureReport.vesselReadyForSail == null || $scope.departureReport.vesselReadyForSail == undefined || $scope.departureReport.vesselReadyForSail.trim()==''){
            logger.logError("Vessel Ready for Sailing is Required.");
            flag = false;
        }else if($scope.departureReport.pobForSailing == null || $scope.departureReport.pobForSailing == undefined || $scope.departureReport.pobForSailing.trim()==''){
            logger.logError("P.O.B for Sailing is Required.");
            flag = false;
        }else if($scope.departureReport.vesselUnberthed == null || $scope.departureReport.vesselUnberthed == undefined || $scope.departureReport.vesselUnberthed.trim()==''){
            logger.logError("Vessel Unberthed is Required.");
            flag = false;
//        }else if($scope.departureReport.cosp == null || $scope.departureReport.cosp == undefined || $scope.departureReport.cosp.trim()==''){
//            logger.logError("Commencement of Sea Passage(COSP) is Required.");
//            flag = false;
//        }else if($scope.departureReport.departureDate == null || $scope.departureReport.departureDate == undefined || $scope.departureReport.departureDate.trim()==''){
//            logger.logError("Departure Date is Required.");
//            flag = false;
        }else if($scope.departureReport.bospDate == null || $scope.departureReport.bospDate == undefined || $scope.departureReport.bospDate.trim()==''){
            logger.logError("BOSP is Required.");
            flag = false;
        }else if($scope.departureReport.etaNextPort == null || $scope.departureReport.etaNextPort == undefined || $scope.departureReport.etaNextPort.trim()==''){
            logger.logError("ETA Next Port is Required.");
            flag = false;
        }
        else if ($scope.departureReport.vesselReadyForSailFoQty == null || $scope.departureReport.vesselReadyForSailFoQty === '') {
            logger.logError("Vessel Ready for Sailing VLSFO Qty is Required.");
            flag = false;
        } else if ($scope.departureReport.vesselReadyForSailDoQty == null || $scope.departureReport.vesselReadyForSailDoQty === '') {
            logger.logError("Vessel Ready for Sailing LSMGO Qty is Required.");
            flag = false;
        } else if ($scope.departureReport.pobForSailingFoQty == null || $scope.departureReport.pobForSailingFoQty === '') {
            logger.logError("P.O.B for Sailing VLSFO Qty is Required.");
            flag = false;
        } else if ($scope.departureReport.pobForSailingDoQty == null || $scope.departureReport.pobForSailingDoQty === '') {
            logger.logError("P.O.B for Sailing LSMGO Qty is Required.");
            flag = false;
        } else if ($scope.departureReport.vesselUnberthedFoQty == null || $scope.departureReport.vesselUnberthedFoQty === '') {
            logger.logError("Vessel Unberthed VLSFO Qty is Required.");
            flag = false;
        } else if ($scope.departureReport.vesselUnberthedDoQty == null || $scope.departureReport.vesselUnberthedDoQty === '') {
            logger.logError("Vessel Unberthed LSMGO Qty is Required.");
            flag = false;
        } else if ($scope.departureReport.bospFoQty == null || $scope.departureReport.bospFoQty === '') {
            logger.logError("BOSP VLSFO Qty is Required.");
            flag = false;
        } else if ($scope.departureReport.bospDoQty == null || $scope.departureReport.bospDoQty === '') {
            logger.logError("BOSP LSMGO Qty is Required.");
            flag = false;
        }

		if ($scope.departureReport.additionalTugUsed == 'YES') {
			if ($scope.tugsMand.mandTugsUsed == null || $scope.tugsMand.mandTugsUsed == undefined || $scope.tugsMand.mandTugsUsed == 0) {
				logger.logError("Mandatory Tugs Used is Required.");
				flag = false;
			} else if ($scope.tugsMand.isBowThrustOpr == 'Y' && ($scope.tugsMand.bowThrustUsed == null || $scope.tugsMand.bowThrustUsed == undefined || $scope.tugsMand.bowThrustUsed == 0)) {
				logger.logError("No. of Bow Thruster Used is Required.");
				flag = false;
			} else if ($scope.tugsMand.mandRemarks == null || $scope.tugsMand.mandRemarks == undefined || $scope.tugsMand.mandRemarks.trim() == '') {
				logger.logError("Remarks for Additional Tugs Used is Required.");
				flag = false;
			}
		}

        
        return flag;
    }

//    $scope.$watchCollection('[departureReport.vesselUnberthed,departureReport.departureDate,departureReport.etaNextPort]', function(newVal,oldVal) {
//       if($scope.departureReport.company=='C0001'){
//        if($scope.departureReport.departureDate!=undefined && $scope.departureReport.departureDate!=null && $scope.departureReport.departureDate!=''){
//            $http.post('app/operations/departurereport/checkArrival', $scope.departureReport).success(function(departureReportResultBean) {
//                if (departureReportResultBean.success == true) {
////                    $scope.dateCheck=false;
////                    debugger;
//                } else {
//                    logger.logError('Departure date & Time should be greater than Arrival date & Time!!');
//                    $scope.departureReport.departureDate='';
//                }
//            }).error(function(data) {
//               // logger.logError("Error Please Try Again");
//            });
//        }
//        
//        if($scope.departureReport.vesselUnberthed!= null && $scope.departureReport.departureDate!= null && $scope.departureReport.etaNextPort!= null 
//                && $scope.departureReport.vesselUnberthed!= undefined && $scope.departureReport.departureDate!= undefined && $scope.departureReport.etaNextPort!= undefined 
//                && $scope.departureReport.vesselUnberthed!= '' && $scope.departureReport.departureDate!= '' && $scope.departureReport.etaNextPort!= '' ){
////            var vslReady = moment($scope.departureReport.vesselReadyForSail, "DD/MM/YYYY HH:mm");
////            var pob = moment($scope.departureReport.pobForSailing, "DD/MM/YYYY HH:mm");
//            var vslUnberthed = moment($scope.departureReport.vesselUnberthed, "DD/MM/YYYY HH:mm");
//            var depDate = moment($scope.departureReport.departureDate, "DD/MM/YYYY HH:mm");
////            var cosp = moment($scope.departureReport.cosp, "DD/MM/YYYY HH:mm");
//            var eta = moment($scope.departureReport.etaNextPort, "DD/MM/YYYY HH:mm");
//            
//            if(vslUnberthed.isSameOrBefore(depDate) ){
//                if( depDate.isBefore(eta) ){
//                    $scope.dateCheck=true;
//                }else{
//                    logger.logError('Please check Departure Date & ETA of Next Port!');
//                    $scope.dateCheck=false;
//                    $scope.dateErrorMsg = 'Please check Departure Date & ETA of Next Port!';
//                }
//            }else{
//                logger.logError('Please check Vessel Unberthed and Departure Timings!');
//                $scope.dateCheck=false;
//                $scope.dateErrorMsg = 'Please check Vessel Unberthed and Departure Timings!';
//            }
//        }
//    }else{
//        $scope.dateCheck=true;
//    }
//        
//    });
    
    $scope.submit = function(departureReportForm){
//      $('#add').attr('disabled',true);
     
             $scope.submitcr(departureReportForm);
//          }else{
////              $('#add').attr('disabled',false);
//              logger.logError(data.message);
//          }
    /*  });*/
  }
    
    $scope.submitcr = function(departureReportForm){
//        $('#add').attr('disabled',true);
        var flag = $scope.departValidation();
        if (flag == true) {
            flag = $scope.robQuantityValidation($scope.departureReport);
        }
        if (flag == true) {
			$scope.departureReport.tugsMand = $scope.tugsMand;
            var flagDateCheck = $scope.dateCheckNew($scope.departureReport);
            if(flagDateCheck == true){
                // Same event date sequence check as save2() and update2()
                var fmt = "DD/MM/YYYY HH:mm";
                var rDate = $scope.departureReport.vesselReadyForSail;
                var pDate = $scope.departureReport.pobForSailing;
                var uDate = $scope.departureReport.vesselUnberthed;
                var bDate = $scope.departureReport.bospDate;

                var mReady = moment(rDate, fmt);
                var mPob = moment(pDate, fmt);
                var mUnberthed = moment(uDate, fmt);
                var mBosp = moment(bDate, fmt);

                var seqError = "";

                if (mPob.isBefore(mReady)) {
                    seqError = "Validation Failed: 'Pilot on Board for Sailing' (" + pDate + ") must be equal to or later than 'Vessel Ready for Sailing' (" + rDate + ").";
                } else if (mUnberthed.isBefore(mPob)) {
                    seqError = "Validation Failed: 'Vessel Unberthed' (" + uDate + ") must be equal to or later than 'Pilot on Board for Sailing' (" + pDate + ").";
                } else if (mBosp.isBefore(mUnberthed)) {
                    seqError = "Validation Failed: 'BOSP' (" + bDate + ") must be equal to or later than 'Vessel Unberthed' (" + uDate + ").";
                }

                if (seqError !== "") {
                    logger.logError(seqError);
                    $scope.saveClick = false;
                    return;
                }
                var vesselUnberthTime = new Date(moment($scope.departureReport.vesselUnberthed, "DD/MM/YYYY HH:mm").format('YYYY-MM-DD HH:mm'));
                var cospTime = new Date(moment($scope.departureReport.cosp, "DD/MM/YYYY HH:mm").format('YYYY-MM-DD HH:mm'));
                var vesselReadyForSail = new Date(moment($scope.departureReport.vesselReadyForSail, "DD/MM/YYYY HH:mm").format('YYYY-MM-DD HH:mm'));
                if (new validationService().checkFormValidity(departureReportForm)) {
//                if (!moment($scope.departureReport.departureDate, 'DD/MM/YYYY HH:mm', true).isValid()) {
//                    logger.logError("Departure Date format should be DD/MM/YYYY hh:mm");
//                    flag = false;
//                } else 
                if (!moment($scope.departureReport.commencedLoading, 'DD/MM/YYYY HH:mm', true).isValid()) {
                    logger.logError("Commenced Loading  format should be DD/MM/YYYY hh:mm");
                    flag = false;
                } else if (!moment($scope.departureReport.completedLoading, 'DD/MM/YYYY HH:mm', true).isValid()) {
                    logger.logError("Completed Loading format should be DD/MM/YYYY hh:mm");
                    flag = false;
                } else if (!moment($scope.departureReport.commencedDischarge, 'DD/MM/YYYY HH:mm', true).isValid()) {
                    logger.logError("Commenced Discharge format should be DD/MM/YYYY hh:mm");
                    flag = false;
                } else if (!moment($scope.departureReport.pobForSailing, 'DD/MM/YYYY HH:mm', true).isValid()) {
                    logger.logError("P.O.B for Sailing format should be DD/MM/YYYY hh:mm");
                    flag = false;
                } else if (!moment($scope.departureReport.vesselReadyForSail, 'DD/MM/YYYY HH:mm', true).isValid()) {
                    logger.logError("Vessel Ready for Sailing format should be DD/MM/YYYY hh:mm");
                    flag = false;
                } else if (!moment($scope.departureReport.completedDischarge, 'DD/MM/YYYY HH:mm', true).isValid()) {
                    logger.logError("Completed Discharge format should be DD/MM/YYYY hh:mm");
                    flag = false;
//                } else if (!moment($scope.departureReport.cosp, 'DD/MM/YYYY HH:mm', true).isValid()) {
//                    logger.logError("Commencement of Sea Passage(COSP) format should be DD/MM/YYYY hh:mm");
//                    flag = false;
                } else if (!moment($scope.departureReport.bospDate, 'DD/MM/YYYY HH:mm', true).isValid()) {
                    logger.logError("BOSP format should be DD/MM/YYYY hh:mm");
                    flag = false;
                } else if (!moment($scope.departureReport.vesselUnberthed, 'DD/MM/YYYY HH:mm', true).isValid()) {
                    logger.logError("Vessel Unberthed format should be DD/MM/YYYY hh:mm");
                    flag = false;
                } else if (!moment($scope.departureReport.etaNextPort, 'DD/MM/YYYY HH:mm', true).isValid()) {
                    logger.logError("ETA Next Port format should be DD/MM/YYYY hh:mm");
                    flag = false;
                } else if ($scope.departureReport.fuelSuppliedDate != null && $scope.departureReport.fuelSuppliedDate.trim() != '' && !moment($scope.departureReport.fuelSuppliedDate, 'DD/MM/YYYY HH:mm', true).isValid()) {
                    logger.logError("Fuel Supplied Date format should be DD/MM/YYYY hh:mm");
                    flag = false;
                } else if($scope.departureReport.reason == null || $scope.departureReport.reason == undefined || $scope.departureReport.reason.trim()==''){
		            logger.logError("Reason is Required.");
		            flag = false;
		            return;
		        }
                //else if (cospTime < vesselUnberthTime == true) {
                //    logger.logError("Vessel Unberthed cannot be greater than Commencement of Sea Passage(COSP)");
                //    flag = false;
                //} 
                else if (vesselUnberthTime < vesselReadyForSail == true) {
                    logger.logError("Vessel Ready For Sailing cannot be greater than Vessel Unberthed");
                    flag = false;
                } 
                
                // ADDED BY SUNDAR FOR INCCU PORT START [INCCU port Report - Update]
                
                else if ($scope.departureReport.portCode == 'INCCU') {
                    $scope.departureReport.nsdIdleBerthDate = $('#nsd_berth_date').find(':text').val();
                    $scope.departureReport.nsdIdleUnberthDate = $('#nsd_unberth_date').find(':text').val();
                    
                    if ($scope.departureReport.nsdIdleBerthDate == null || $scope.departureReport.nsdIdleBerthDate == undefined || $scope.departureReport.nsdIdleBerthDate.trim() == '') {
                        logger.logError("NSD Idle Berth Date is Required.");
                        flag = false;
                    } else {
                        if (!moment($scope.departureReport.nsdIdleBerthDate, 'DD/MM/YYYY HH:mm', true).isValid()) {
                            logger.logError("NSD Idle Berth format should be DD/MM/YYYY hh:mm");
                            flag = false;
                        }
                    }

                    if ($scope.departureReport.nsdIdleUnberthDate == null || $scope.departureReport.nsdIdleUnberthDate == undefined || $scope.departureReport.nsdIdleUnberthDate.trim() == '') {
                        logger.logError("NSD Idle Unberth Date is Required.");
                        flag = false;
                    } else {
                        if (!moment($scope.departureReport.nsdIdleUnberthDate, 'DD/MM/YYYY HH:mm', true).isValid()) {
                            logger.logError("NSD Idle Unberth format should be DD/MM/YYYY hh:mm");
                            flag = false;
                        }
                    }
               }
            
              // END
                
                // ADDED BY SUNDAR FOR ESVGO PORT (FLA & LLA - Spain Port)
                
                else if ($scope.departureReport.portCode == 'ESVGO') {
                    $scope.departureReport.lastLineAshore = $('#last_line_ashore').find(':text').val();
                    
                    if ($scope.departureReport.lastLineAshore == null || $scope.departureReport.lastLineAshore == undefined || $scope.departureReport.lastLineAshore.trim() == '') {
                        logger.logError("Last Line Ashore Date is Required.");
                        flag = false;
                    } else {
                        if (!moment($scope.departureReport.lastLineAshore, 'DD/MM/YYYY HH:mm', true).isValid()) {
                            logger.logError("Last Line Ashore format should be DD/MM/YYYY hh:mm");
                            flag = false;
                        }
                    }
                }
            
                // END
                
                else if ($scope.departureReport.usedCranes != '' && $scope.departureReport.usedCranes > 0) {
                    for ( var crane in $scope.departureReport.craneList) {
                        if (flag) {
                            if ($scope.departureReport.craneList[crane].craneHours == '' && $scope.departureReport.craneList[crane].craneMins == '') {
                                flag = false;
                                logger.logError("Crane Hour should not empty.");
                            }
                        }
                    }
                } else if ($scope.departureReport.portCode == 'OMSOH') {
                    if ($scope.departureReport.estimateOverTime == null) {
                        flag = false;
                        logger.logError("Estimate Over Time should not be empty");
                    }
                }else if ($scope.departureReport.portCode == 'AEKLF') {
                    if ($scope.departureReport.moorBoattHrs == null || $scope.departureReport.moorBoattHrs==0 ) {
                        // ||  ($scope.departureReport.moorBoattHrs).toUpperCase()!=('Nil').toUpperCase()
                        flag = false;
                        logger.logError(" Mooring Boat hours should not be empty");
                    }
                } else if ($scope.departureReport.portCode == 'CNTAG') {
                    if ($scope.departureReport.pilotageRiverHrs == null || $scope.departureReport.pilotageSeaHrs== '' || $scope.departureReport.pilotageRiverHrs == '' 
                        || $scope.departureReport.pilotageSeaHrs==null) {
                        // ||  ($scope.departureReport.moorBoattHrs).toUpperCase()!=('Nil').toUpperCase()
                        flag = false;
                        logger.logError(" Pilotage River hours or Pilotage Sea hours should not be empty");
                    }
                } else if ($scope.departureReport.foSuppliedQty != '' && $scope.departureReport.foSuppliedRate != '') {
                    if($scope.departureReport.foSuppliedQty > 0){
                        if(parseFloat($scope.departureReport.foSuppliedRate) == 0){
                            flag = false;
                            logger.logError("Fuel Supplied Rate is required");
                        }
                    } 
                    else if($scope.departureReport.foSuppliedRate > 0 ){
                        if(parseFloat($scope.departureReport.foSuppliedQty) == 0){
                            flag = false;
                            logger.logError("Fuel Supplied Qty is required");
                        }
                    }
                } 
                
                else if ($scope.departureReport.lsMgoQty != '' && $scope.departureReport.lsMgoRate != '') {
                    if($scope.departureReport.lsMgoQty > 0){
                        if(parseFloat($scope.departureReport.lsMgoRate) == 0){
                            flag = false;
                            logger.logError("LSMGO Rate is required");
                        }
                    } 
                    else if($scope.departureReport.lsMgoRate > 0 ){
                        if(parseFloat($scope.departureReport.lsMgoQty) == 0){
                            flag = false;
                            logger.logError("LSMGO Qty is required");
                        }
                    }
                }
                else if ($scope.departureReport.vlsFoQty != '' && $scope.departureReport.vlsFoRate != '') {
                    if($scope.departureReport.vlsFoQty > 0){
                        if(parseFloat($scope.departureReport.vlsFoRate) == 0){
                            flag = false;
                            logger.logError("VLSFO Rate is required");
                        }
                    } 
                    else if($scope.departureReport.vlsFoRate > 0 ){
                        if(parseFloat($scope.departureReport.vlsFoQty) == 0){
                            flag = false;
                            logger.logError("VLSFO Qty is required");
                        }
                    }
                }
                
                else {
                    var mgoCheck=false;
                    var vlsfoCheck=false;

                    for ( var index in $scope.departureReport.bunkerTypeList) {
                        if ($scope.departureReport.bunkerTypeList[index].bunkerId == 'BT012') {
                            var quantity = $scope.departureReport.bunkerTypeList[index].bunkerDeparture;
                            if (quantity < 15) {
                               // logger.logError("Bunker Fuel Quantity should not less than 15MT.");
//                                flag = false;
                            }else{
                                vlsfoCheck= true;
                                flag = true;
                                break;
                            }
                        }
                        if ($scope.departureReport.bunkerTypeList[index].bunkerId == 'BT010') {
                            var quantity = $scope.departureReport.bunkerTypeList[index].bunkerDeparture;
                            if (quantity < 15) {
                                //logger.logError("Bunker Fuel Quantity should not less than 15MT.");
//                                flag = false;
                            }
                            else{
                              
                                 mgoCheck= true;
                                 flag = true;
                                 break;
                                }
                        }
                    }
                    
                    if(!mgoCheck && !vlsfoCheck){
                        
//                        logger.logError("Bunker Fuel Quantity should not less than 15MT.");
//                        flag = false;
                        
                    }
                }
                if(flag){
                    if($scope.getVslFlag == "J"){
                        if(parseFloat($scope.departureReport.foSuppliedQty)>0 && parseFloat($scope.departureReport.foSuppliedRate)>0
                                && $scope.departureReport.fuelSuppliedDate  != null && $scope.departureReport.fuelSuppliedDate != ''){
                            flag=true;
                        }else if(parseFloat($scope.departureReport.foSuppliedQty)==0){
                            flag=true;
                        }else{
                            console.log("GET FLAG=> "+$scope.getVslFlag);
                                if($scope.departureReport.foSuppliedRate == null || parseFloat($scope.departureReport.foSuppliedRate) == 0){
                                    flag=false;
                                    logger.logError("FO Supplied Rate must be greater than 0");
                                }else if($scope.departureReport.fuelSuppliedDate == null || $scope.departureReport.fuelSuppliedDate == ''){
                                    flag=false;
                                    logger.logError("Fuel Supplied Date is required");
                                }
                        }
                    }else{
                        if(parseFloat($scope.departureReport.foSuppliedQty)>0 && parseFloat($scope.departureReport.foSuppliedRate)>0){
                            flag=true;
                        }else if(parseFloat($scope.departureReport.foSuppliedQty)==0){
                            flag=true;
                        }
                    }
                }
                if(flag){
                    if($scope.getVslFlag == "J"){
                        if(parseFloat($scope.departureReport.goSuppliedQty)>0 && parseFloat($scope.departureReport.goSuppliedRate)>0
                                && $scope.departureReport.fuelSuppliedDate  != null && $scope.departureReport.fuelSuppliedDate != ''){
                            flag=true;
                        }else if(parseFloat($scope.departureReport.goSuppliedQty)==0){
                            flag=true;
                        }else{
                                if($scope.departureReport.goSuppliedRate == null || parseFloat($scope.departureReport.goSuppliedRate) == 0){
                                    flag=false;
                                    logger.logError("GO Supplied Rate must be greater than 0");
                                }else if($scope.departureReport.fuelSuppliedDate == null || $scope.departureReport.fuelSuppliedDate == ''){
                                    flag=false;
                                    logger.logError("Fuel Supplied Date is required");
                                }
                        }
                    }else{
                        if(parseFloat($scope.departureReport.goSuppliedQty)>0 && parseFloat($scope.departureReport.goSuppliedRate)>0){
                            flag=true;
                        }else if(parseFloat($scope.departureReport.goSuppliedQty)==0){
                            flag=true;
                        }
                    }
                }
                if (flag == true && $scope.saveClick==false) {
                    
                    if($scope.departureReport.tuesCheck == null){
                        if ($scope.departureReport.port!='' && $scope.departureReport.port!=undefined)
                        {
                        var port = $scope.departureReport.port;
                        var portSplit = port.split("-");
                        var portCode = portSplit[1].trim();

                        //get Company by port
                     
                            $http.post('app/operations/departurereport/getCompany', portCode).success(function(data) {                  
                                console.log(data);
                                var company = data.companyId;
                                if(company == "C0017" || (company == "C0011" && (portCode == 'PICT' || portCode == 'KGTL')) || (portCode == 'MYPKL' || portCode == 'MYPKG')){
                                    logger.logError("LightDues is Mandatory!!");
                                   
                                
                    }else{
                    
                    $scope.saveClick=false;
                    var flagCompletedCommencementLoading = $scope.completedCommencementLoadingValidation($scope.departureReport);
                    if(flagCompletedCommencementLoading == true){
                        var flagCompletedCommencementDeparture = $scope.completedCommencementDepartureValidation($scope.departureReport);
                        if(flagCompletedCommencementDeparture == true){
                            var flagPreviousDepartureDate = $scope.previousDepartureDate($scope.departureReport);
                            if(flagPreviousDepartureDate == true){
                                var remarkscheck = true;
                                for(var i = 0; i<$scope.departureReport.miscelList.length; i++){
                                   // if($scope.departureReport.miscelList[i].description.includes("others")){
                                        if($scope.departureReport.miscelList[i].remarks != null && $scope.departureReport.miscelList[i].remarks != '' && $scope.departureReport.miscelList[i].remarks != undefined){
                                            
                                        }else{
                                            logger.logError(+i+1+"-Please Enter Remarks");
                                            $scope.saveClick=false;
                                            remarkscheck = false;
                                        } 
                                    //}
                                    
                                }
                            if(remarkscheck == true){
                                ngDialog.open({
                                    scope : $scope,
                                    template : 'vesseldeparturepopupdialogbox',
                                    controller : $controller('vesseldepartureCtrl', {
                                        $scope : $scope
                                    }),
                                    className : 'ngdialog-theme-plain',
                                    showClose : false,
                                    closeByDocument : false,
                                    closeByEscape : false,
                                    preCloseCallback : $scope.getList
                                    
                                });
                             }
                            }else{
                                logger.logError('Departure date & Time should be greater than Arrival date & Time!!');
                                //$scope.departureReport.departureDate=''; 
                                $scope.saveClick=false;
                            }
                        }else{
                            //$scope.departureReport.completedDischarge= '';
                            logger.logError("completedDischarge should be greater than commencedDischarge");
                            $scope.saveClick=false;
                        }
                    }else{
                        //$scope.departureReport.completedLoading = '';
                        logger.logError("completedLoading should be greater than commencedLoading");
                        $scope.saveClick=false;
                    }
                    
                   /* */
                }
                            });
            } else {
//                $('#add').attr('disabled',false);
                toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew(departureReportForm.$validationSummary), 555000, 'trustedHtml');
            }
        }else{
            
            $scope.saveClick=false;
            var flagCompletedCommencementLoading = $scope.completedCommencementLoadingValidation($scope.departureReport);
            if(flagCompletedCommencementLoading == true){
                var flagCompletedCommencementDeparture = $scope.completedCommencementDepartureValidation($scope.departureReport);
                if(flagCompletedCommencementDeparture == true){
                    var flagPreviousDepartureDate = $scope.previousDepartureDate($scope.departureReport);
                    if(flagPreviousDepartureDate == true){
                        var remarkscheck = true;
                        for(var i = 0; i<$scope.departureReport.miscelList.length; i++){
                           // if($scope.departureReport.miscelList[i].description.includes("others")){
                                if($scope.departureReport.miscelList[i].remarks != null && $scope.departureReport.miscelList[i].remarks != '' && $scope.departureReport.miscelList[i].remarks != undefined){
                                  
                                }else{
                                    logger.logError(+i+1+"-Please Enter Remarks");
                                    $scope.saveClick=false;
                                    remarkscheck = false;
                                } 
                           // }
                            
                        }
                    if(remarkscheck == true){
                        ngDialog.open({
                            scope : $scope,
                            template : 'vesseldeparturepopupdialogbox',
                            controller : $controller('vesseldepartureCtrl', {
                                $scope : $scope
                            }),
                            className : 'ngdialog-theme-plain',
                            showClose : false,
                            closeByDocument : false,
                            closeByEscape : false,
                            preCloseCallback : $scope.getList
                            
                        });
                      }
                    }else{
                        logger.logError('Departure date & Time should be greater than Arrival date & Time!!');
                        //$scope.departureReport.departureDate=''; 
                        $scope.saveClick=false;
                    }
                }else{
                    //$scope.departureReport.completedDischarge= '';
                    logger.logError("completedDischarge should be greater than commencedDischarge");
                    $scope.saveClick=false;
                }
            }else{
                //$scope.departureReport.completedLoading = '';
                logger.logError("completedLoading should be greater than commencedLoading");
                $scope.saveClick=false;
            }
            
           /* */
        }
                
                }else{
            logger.logError($scope.dateErrorMsg);
        }
        }
//        else{
//            $('#add').attr('disabled',false);
//        }
    }else{
        logger.logError('Please check Vessel Unberthed, Departure Timings & ETA of Next Port Timings'); 
    }
        
        }
    }
	
	function generateSelectivity(id) {

		$timeout(function () {

			$("#" + id).multiselect({
				maxHeight: 200,
				includeSelectAllOption: true,
				selectAllText: 'Select All',
				enableFiltering: true,
				enableCaseInsensitiveFiltering: true,
				filterPlaceholder: 'Search',
				onDropdownHide: function (event) {

				}
			});

			$("#" + id).multiselect('refresh');
			$("#" + id).parent().find('.btn-group button').addClass('width_100 input-sm line-height-5');

		}, 0);
	};
	
	$scope.cleardata = function (id) {
		$timeout(function () {
			//  $("#"+id).multiselect('deselectAll', false);
			$("#" + id).multiselect('updateButtonText');
			$("#" + id).multiselect('rebuild');

		}, 2, false);
	};
	
});



app.controller('vesseldepartureCtrl', function($scope, $rootScope,sharedProperties, 
        logger,$http,$filter, $location,$stateParams, validationService, toaster, $window,ngDialog, $timeout) {
   
    $scope.showdepartureDate = false;
    $scope.showcommencedLoading = false;
    $scope.showcompletedLoading = false;
    $scope.showcommencedDischarge = false;    
    $scope.showpobForSailing = false;
    $scope.showvesselReadyForSail =false;
    $scope.showcompletedDischarge =false;
    $scope.showcosp =false;
    $scope.showvesselUnberthed =false;
    $scope.showsailingDelayHrs =false;
    $scope.showsailingDelayMin =false;
    $scope.showvesselRelatedHrs =false;
    $scope.showvesselRelatedMin =false;
    $scope.showoperationalDelayHrs = false;
    $scope.showoperationalDelayMins =false;
    $scope.showtug1Hour =false;
    $scope.showtug1Min =false;
    $scope.showportStayHours =false;
    $scope.showportStayMins =false;
    $scope.showdftAft =false;
    $scope.showdftFwd =false;
    $scope.showetaNextPort =false;
    $scope.showspeed =false;
    $scope.showmiscellaneousCost =false;
    $scope.showhatchCoverMoves =false;
    $scope.showtotalHatchCoverMoves =false;
    $scope.shownextport =false;
    $scope.showgearBox =false;
    $scope.showgearBox20 =false;
    $scope.showgearBox40 =false;
    $scope.showancillaries =false;
    $scope.showslotLoss =false;
    $scope.showfoConsumpionQty =false;
    $scope.showgoConsumptionQty =false;
    $scope.showfuelSuppliedDate =false;    
    $scope.showfoSuppliedQty =false;
    $scope.showfoSuppliedRate =false;
    $scope.showgoSuppliedQty =false;    
    $scope.showgoSuppliedRate =false;
    $scope.showpilotHrs =false;
    $scope.showmoorBoattHrs =false;
    $scope.showonDeck =false;
    $scope.showunderDeck =false;
    $scope.shownumOfBerth =false;    
    $scope.showtug1Hour = false;
    $scope.showtug1Min = false;
    $scope.showtug2Hour = false;
    $scope.showtug2Min = false;
    $scope.showtug3Hour = false;
    $scope.showtug3Min = false;
    $scope.showtug4Hour = false;
    $scope.showtug4Min = false;
    
    
    $scope.showlsFoqty =false;
    $scope.showlsFoRate =false;
    $scope.showlsMgoQty =false;
    $scope.showlsMgoRate =false;
    $scope.showhsFoQty =false;
    $scope.showhsFoRate =false;
    $scope.showvlsFoQty =false;
    $scope.showvlsFoRate =false;
    $scope.showNoOfPilotage =false;
    $scope.showDieselPrice =false;
    $scope.showCustomsOvertimeHrsLoading =false;
    $scope.showCustomsOvertimeHrsDischarge =false;
    $scope.showLashingUnlashingEmptyCont =false;
    $scope.showLashingUnlashingFullCont =false;
    $scope.showItt20Container =false;
    $scope.showItt40Container =false;
    $scope.showItt45Container =false;
	$scope.showIttEmpty20Container =false;
	$scope.showIttEmpty40Container =false;
    $scope.showHkgTugInTime =false;
    $scope.showHkgTugOutTime =false;
    $scope.showBunkerAdjHours =false;
    $scope.showLashingUnlashing =false;
    $scope.showNmOverTenMiles =false;
    $scope.showNoOfWatchman =false;
    $scope.showNoOfShift =false;
    $scope.showCraneOtHours =false;
    $scope.showSuezCanalTransitCharges =false;
    
    $scope.showreceivedfuelquantityRate = false;
    $scope.showreceivedgasquantityRate = false;
    $scope.showreceivedwaterquantityRate = false;
    $scope.showreceivedmiscellaneousquantityRate = false;
    $scope.showreceivedfobargingquantityrate = false;
    $scope.showreceivedgobargingquantityrate = false;
    $scope.showreceivedartilleryquantityRate = false;
    $scope.showreceivedindustrialquantityrate = false;
    
    $scope.showreceivedlsFuelOilquantityRate =false;
    $scope.showreceivedLSMGOquantityRate =false;
    $scope.showreceivedHSFOquantityRate =false;
    $scope.showreceivedVLSFOquantityRate=false;
    
    
    
    
    $scope.showrobArrivalfuelquantityRate = false;
    $scope.showrobArrivalgasquantityRate = false;
    $scope.showrobArrivalwaterquantityRate = false;
    $scope.showrobArrivalmiscellaneousquantityRate = false;
    $scope.showrobArrivalfobargingquantityrate = false;
    $scope.showrobArrivalgobargingquantityrate = false;
    $scope.showrobArrivalartilleryquantityRate = false;
    $scope.showrobArrivalindustrialquantityrate = false;
    
    $scope.showrobArrivallsFuelOilquantityRate =false;
    $scope.showrobArrivalLSMGOquantityRate =false;
    $scope.showrobArrivalHSFOquantityRate =false;
    $scope.showrobArrivalVLSFOquantityRate=false;
    
    
    
    $scope.showdeparturefuelquantityRate = false;
    $scope.showdeparturegasquantityRate = false;
    $scope.showdeparturewaterquantityRate = false;
    $scope.showdeparturemiscellaneousquantityRate = false;
    $scope.showdeparturefobargingquantityrate = false;
    $scope.showdeparturegobargingquantityrate = false;
    $scope.showdepartureartilleryquantityRate = false;
    $scope.showdepartureindustrialquantityrate = false;
    
    $scope.showdeparturelsFuelOilquantityRate =false;
    $scope.showdepartureLSMGOquantityRate =false;
    $scope.showdepartureHSFOquantityRate =false;
    $scope.showdepartureVLSFOquantityRate=false;
    
    $scope.showusedCranes = false;
    $scope.showtotalCraneWrkHrs = false;
    $scope.showtotalMoves = false;
    $scope.shownetProductvity = false;
    $scope.showremarks = false;
    $scope.showestimateOverTime =false;
    $scope.showStatusHour =false;
    $scope.showStatusMin =false;
    $scope.showShifting =false;
    $scope.showAdditionalShifting =false;
//    $scope.showDardanellesPassage =false;
    $scope.showTugServiceWithoutShipAid =false;
    $scope.showTugPushing =false;
    $scope.showTugOvertime =false;
    $scope.showDoubleBanging =false;
    $scope.showNsdIdleBerthDate =false;
    $scope.showNsdIdleUnberthDate =false;
    $scope.showLastLineAshore =false;
    $scope.showBerthOneAndTwo =false;
    $scope.showDepartureSpeedBoatHrs =false;
    $scope.showShorePowerUsage =false;
    $scope.showLashingUnlashingContainerCountOnHoliday =false;
    $scope.showReHatchCover =false;
    $scope.showAdditionalTugUsed =false;
    $scope.showMotorBoatUsedDays =false;
    $scope.showLashingUnlashingContainerCountAfterMidNight =false;
    $scope.showHatchCoverMovesDuringTheHoliday =false;
    $scope.showHatchCoverMovesAfterMidNight =false;
    $scope.showNoOfGangsUsed =false;
    $scope.showNumberOfMarineEventAlert =false;
    $scope.showShipGarbageVolume =false;
	$scope.showNumberOfRopesUsed = false;
	$scope.showTotalOilConsumption = false;
	$scope.showFuelPriceForMgo = false;
	$scope.showLashingUnlashingCtnr = false;
	$scope.showHatchCoverOvertimeShift = false;
	$scope.showNoOfOvertimeHatchesShift1 = false;
	$scope.showNoOfOvertimeHatchesShift2 = false;
	$scope.showNoOfOvertimeHatchesShift3 = false;
	$scope.showNoOfOvertimeHatchesShift4 = false;
	$scope.showScnt = false;
	$scope.showSdrRate = false;
	$scope.showTiresOnDeck = false;
	$scope.showBerthToBerthShifting = false;
	$scope.showHatchCoverCbmM3 = false;
    
    //check Condition duplicate Starts
   
//    if($scope.olddepartureReport.departureDate != $scope.departureReport.departureDate){      
//        $scope.showdepartureDate =true;
//
//    }
    if($scope.olddepartureReport.commencedLoading != $scope.departureReport.commencedLoading){      
        $scope.showcommencedLoading =true;

    } 
    if($scope.olddepartureReport.completedLoading != $scope.departureReport.completedLoading){      
        $scope.showcompletedLoading =true;

    }
    if($scope.olddepartureReport.commencedDischarge != $scope.departureReport.commencedDischarge){      
        $scope.showcommencedDischarge =true;

    }
    if($scope.olddepartureReport.pobForSailing != $scope.departureReport.pobForSailing){      
        $scope.showpobForSailing =true;

    }
    if($scope.olddepartureReport.vesselReadyForSail != $scope.departureReport.vesselReadyForSail){      
        $scope.showvesselReadyForSail =true;

    }
    if($scope.olddepartureReport.completedDischarge != $scope.departureReport.completedDischarge){      
        $scope.showcompletedDischarge =true;

    }
//    if($scope.olddepartureReport.cosp != $scope.departureReport.cosp){      
//        $scope.showcosp =true;
//
//    }
    if($scope.olddepartureReport.vesselUnberthed != $scope.departureReport.vesselUnberthed){      
        $scope.showvesselUnberthed =true;

    }
    if($scope.olddepartureReport.sailingDelayHrs != $scope.departureReport.sailingDelayHrs){      
        $scope.showsailingDelayHrs =true;

    }
    if($scope.olddepartureReport.sailingDelayMin != $scope.departureReport.sailingDelayMin){      
        $scope.showsailingDelayMin =true;

    }if($scope.olddepartureReport.vesselRelatedHrs != $scope.departureReport.vesselRelatedHrs){      
        $scope.showvesselRelatedHrs =true;

    }if($scope.olddepartureReport.vesselRelatedMin != $scope.departureReport.vesselRelatedMin){      
        $scope.showvesselRelatedMin =true;

    }if($scope.olddepartureReport.operationalDelayHrs != $scope.departureReport.operationalDelayHrs){      
        $scope.showoperationalDelayHrs = true;
        

    }if($scope.olddepartureReport.operationalDelayMin != $scope.departureReport.operationalDelayMin){      
        $scope.showoperationalDelayMins =true;
        

    }
    if($scope.olddepartureReport.portStayHours != $scope.departureReport.portStayHours){      
        $scope.showportStayHours = true;
    }
    if($scope.olddepartureReport.portStayMins != $scope.departureReport.portStayMins){      
        $scope.showportStayMins =true;
    }  
    
    if($scope.olddepartureReport.dftAft != $scope.departureReport.dftAft){      
        $scope.showdftAft =true;
    }      
    
    if($scope.olddepartureReport.dftFwd != $scope.departureReport.dftFwd){      
        $scope.showdftFwd =true;
    }  
    
    if($scope.olddepartureReport.nextport != $scope.departureReport.nextport){      
        $scope.shownextport =true;
    }  
    
    if($scope.olddepartureReport.etaNextPort != $scope.departureReport.etaNextPort){      
        $scope.showetaNextPort =true;
    }  
    
    if($scope.olddepartureReport.speed != $scope.departureReport.speed){      
        $scope.showspeed =true;
    }  
    
    if($scope.olddepartureReport.miscellaneousCost != $scope.departureReport.miscellaneousCost){      
        $scope.showmiscellaneousCost =true;
    } 
    
    if($scope.olddepartureReport.hatchCoverMoves != $scope.departureReport.hatchCoverMoves){      
        $scope.showhatchCoverMoves =true;
    } 
    
    if($scope.olddepartureReport.totalHatchCoverMoves != $scope.departureReport.totalHatchCoverMoves){      
        $scope.showtotalHatchCoverMoves =true;
    } 
    
    if($scope.olddepartureReport.gearBox != $scope.departureReport.gearBox){      
        $scope.showgearBox =true;
    } 
    
    if($scope.olddepartureReport.gearBox20 != $scope.departureReport.gearBox20){      
        $scope.showgearBox20 =true;
    } 
    
    if($scope.olddepartureReport.gearBox40 != $scope.departureReport.gearBox40){      
        $scope.showgearBox40 =true;
    } 
    
    if($scope.olddepartureReport.ancillaries != $scope.departureReport.ancillaries){      
        $scope.showancillaries =true;
    } 
    
    if($scope.olddepartureReport.slotLoss != $scope.departureReport.slotLoss){      
        $scope.showslotLoss =true;
    } 
    if($scope.olddepartureReport.foConsumpionQty != $scope.departureReport.foConsumpionQty){      
        $scope.showfoConsumpionQty =true;
    } 
    if($scope.olddepartureReport.goConsumptionQty != $scope.departureReport.goConsumptionQty){      
        $scope.showgoConsumptionQty =true;
    } 
    if($scope.olddepartureReport.fuelSuppliedDate != $scope.departureReport.fuelSuppliedDate){      
       
        if($scope.olddepartureReport.fuelSuppliedDate == null && $scope.departureReport.fuelSuppliedDate == ''){      
            $scope.showfuelSuppliedDate =false;
        }else{
            $scope.showfuelSuppliedDate =true;
        } 
        
       
    } 
    if($scope.olddepartureReport.foSuppliedQty != $scope.departureReport.foSuppliedQty){      
        $scope.showfoSuppliedQty =true;
    } 
    if($scope.olddepartureReport.foSuppliedRate != $scope.departureReport.foSuppliedRate){      
        $scope.showfoSuppliedRate =true;
    } 
    if($scope.olddepartureReport.goSuppliedQty != $scope.departureReport.goSuppliedQty){      
        $scope.showgoSuppliedQty =true;
    } 
    if($scope.olddepartureReport.goSuppliedRate != $scope.departureReport.goSuppliedRate){      
        $scope.showgoSuppliedRate =true;
    } 
    
    
    if($scope.olddepartureReport.lsFoqty != $scope.departureReport.lsFoqty){      
        $scope.showlsFoqty =true;
    } 
    if($scope.olddepartureReport.lsFoRate != $scope.departureReport.lsFoRate){      
        $scope.showlsFoRate =true;
    } 
    if($scope.olddepartureReport.lsMgoQty != $scope.departureReport.lsMgoQty){      
        $scope.showlsMgoQty =true;
    } 
    if($scope.olddepartureReport.lsMgoRate != $scope.departureReport.lsMgoRate){      
        $scope.showlsMgoRate =true;
    } 
    if($scope.olddepartureReport.hsFoQty != $scope.departureReport.hsFoQty){      
        $scope.showhsFoQty =true;
    } 
    if($scope.olddepartureReport.hsFoRate != $scope.departureReport.hsFoRate){      
        $scope.showhsFoRate =true;
    } 
    if($scope.olddepartureReport.vlsFoQty != $scope.departureReport.vlsFoQty){      
        $scope.showvlsFoQty =true;
    } 
    if($scope.olddepartureReport.vlsFoRate != $scope.departureReport.vlsFoRate){      
        $scope.showvlsFoRate =true;
    } 
    if($scope.olddepartureReport.noOfPilotage != $scope.departureReport.noOfPilotage){      
        $scope.showNoOfPilotage =true;
    } 
    if($scope.olddepartureReport.dieselPrice != $scope.departureReport.dieselPrice){      
        $scope.showDieselPrice =true;
    }
    if($scope.olddepartureReport.customsOvertimeHrsLoading != $scope.departureReport.customsOvertimeHrsLoading){      
        $scope.showCustomsOvertimeHrsLoading =true;
    }
    if($scope.olddepartureReport.customsOvertimeHrsDischarge != $scope.departureReport.customsOvertimeHrsDischarge){      
        $scope.showCustomsOvertimeHrsDischarge =true;
    }
    
    // ADDED BY SUGAND
    
    if($scope.olddepartureReport.lashingUnlashingEmptyCont != $scope.departureReport.lashingUnlashingEmptyCont){      
        $scope.showLashingUnlashingEmptyCont =true;
    }
    if($scope.olddepartureReport.lashingUnlashingFullCont != $scope.departureReport.lashingUnlashingFullCont){      
        $scope.showLashingUnlashingFullCont =true;
    }
    
    // END
    
    // ADDED BY SUNDAR FOR CICT PORT
    
    if($scope.olddepartureReport.itt20Container != $scope.departureReport.itt20Container){      
        $scope.showItt20Container =true;
    }
    if($scope.olddepartureReport.itt40Container != $scope.departureReport.itt40Container){      
        $scope.showItt40Container =true;
    }
    if($scope.olddepartureReport.itt45Container != $scope.departureReport.itt45Container){      
        $scope.showItt45Container =true;
    }
	
	// ADDED BY JAWAHIR FOR IMICT PORT (TT2500098)
	
	if($scope.olddepartureReport.ittEmpty20Container != $scope.departureReport.ittEmpty20Container){      
	    $scope.showIttEmpty20Container =true;
	}
	if($scope.olddepartureReport.ittEmpty40Container != $scope.departureReport.ittEmpty40Container){      
	    $scope.showIttEmpty40Container =true;
	}
    
    // END
    
    // ADDED BY SUNDAR FOR CNDCB PORT
    
    if($scope.olddepartureReport.hkgTugInTime != $scope.departureReport.hkgTugInTime){      
        $scope.showHkgTugInTime =true;
    }
    if($scope.olddepartureReport.hkgTugOutTime != $scope.departureReport.hkgTugOutTime){      
        $scope.showHkgTugOutTime =true;
    }
    
    // END
    
    // ADDED BY SUNDAR FOR PSA PORT
    
    if($scope.olddepartureReport.bunkerAdjHours != $scope.departureReport.bunkerAdjHours){      
        $scope.showBunkerAdjHours = true;
    }
    
    if($scope.olddepartureReport.numberOfMarineEventAlert != $scope.departureReport.numberOfMarineEventAlert){      
        $scope.showNumberOfMarineEventAlert = true;
    }
    
    // END
    
    // ADDED BY SUNDAR FOR CITPL PORT (Lashing / Unlashing - CITPL) && (Lashing and Unlashing charges at YEADE port)
    
    if($scope.olddepartureReport.lashingUnlashing != $scope.departureReport.lashingUnlashing){      
        $scope.showLashingUnlashing = true;
    }
    
    // END
    
    // ADDED BY SUNDAR FOR CHINA PORTS (Pilotage -China)
    
    if($scope.olddepartureReport.nmOverTenMiles != $scope.departureReport.nmOverTenMiles){      
        $scope.showNmOverTenMiles = true;
    }
    
    // END
    
    // ADDED BY SUNDAR FOR OMSOH PORT (Port Tariff - OMSOH)
    
    if($scope.olddepartureReport.craneOtHours != $scope.departureReport.craneOtHours){      
        $scope.showCraneOtHours = true;
    }
    
    // END
    
    // ADDED BY SUNDAR FOR EGSUZ PORT (Suez canal transit / Dardanelles / Lashing & Unlashing / MIsc cost)
    
    if($scope.olddepartureReport.suezCanalTransitCharges != $scope.departureReport.suezCanalTransitCharges){      
        $scope.showSuezCanalTransitCharges = true;
    }
    
    // END
    
    // ADDED BY SUNDAR FOR MOROCCO PORTS (Morocco PORT Tariff)
    
    if($scope.olddepartureReport.noOfWatchman != $scope.departureReport.noOfWatchman){      
        $scope.showNoOfWatchman = true;
    }
    
    if($scope.olddepartureReport.noOfShift != $scope.departureReport.noOfShift){      
        $scope.showNoOfShift = true;
    }
    
    // END

	// ADDED BY JAWAHIR FOR ESTTI PORT (TT2500023)

	if($scope.olddepartureReport.numberOfRopesUsed != $scope.departureReport.numberOfRopesUsed){      
	    $scope.showNumberOfRopesUsed = true;
	}

   // END

	// ADDED BY JAWAHIR FOR LIBYA PORT (TT2500077)

	if($scope.olddepartureReport.hatchCoverCbmM3 != $scope.departureReport.hatchCoverCbmM3){      
	    $scope.showHatchCoverCbmM3 = true;
	}
	
	// END

	// ADDED BY JAWAHIR FOR IDSUB PORT (TT2500047)

	if($scope.olddepartureReport.totalOilConsumption != $scope.departureReport.totalOilConsumption){      
	    $scope.showTotalOilConsumption = true;
	}

	// ADDED BY JAWAHIR FOR AECSP, AEKHL PORT (TT2500111)

	if($scope.olddepartureReport.fuelPriceForMgo != $scope.departureReport.fuelPriceForMgo){      
	    $scope.showFuelPriceForMgo = true;
	}

	// ADDED BY JAWAHIR FOR AECSP, AEKHL PORT (TT2500111)

	if($scope.olddepartureReport.lashingUnlashingCtnr != $scope.departureReport.lashingUnlashingCtnr){      
	    $scope.showLashingUnlashingCtnr = true;
	}
	

	// ADDED BY JAWAHIR FOR ESCSP PORT (TT2500147)
	
	const areHatchCoverOvertimeShiftSame = $scope.olddepartureReport.hatchCoverOvertimeShift.join(',') === $scope.departureReport.hatchCoverOvertimeShift.join(',');

	if(!areHatchCoverOvertimeShiftSame){      
	    $scope.showHatchCoverOvertimeShift = true;
	}

	// ADDED BY JAWAHIR FOR ESCSP PORT (TT2500147)

	if($scope.olddepartureReport.noOfOvertimeHatchesShift1 != $scope.departureReport.noOfOvertimeHatchesShift1){      
	    $scope.showNoOfOvertimeHatchesShift1 = true;
	}

	if($scope.olddepartureReport.noOfOvertimeHatchesShift2 != $scope.departureReport.noOfOvertimeHatchesShift2){      
	    $scope.showNoOfOvertimeHatchesShift2 = true;
	}

	if($scope.olddepartureReport.noOfOvertimeHatchesShift3 != $scope.departureReport.noOfOvertimeHatchesShift3){      
	    $scope.showNoOfOvertimeHatchesShift3 = true;
	}

	if($scope.olddepartureReport.noOfOvertimeHatchesShift4 != $scope.departureReport.noOfOvertimeHatchesShift4){      
	    $scope.showNoOfOvertimeHatchesShift4 = true;
	}

	// ADDED BY JAWAHIR FOR EGSUZ PORT (TT2500044)

	if($scope.olddepartureReport.scnt != $scope.departureReport.scnt){      
	    $scope.showScnt = true;
	}

	// ADDED BY JAWAHIR FOR EGSUZ PORT (TT2500044)

	if($scope.olddepartureReport.sdrRate != $scope.departureReport.sdrRate){      
	    $scope.showSdrRate = true;
	}

	// ADDED BY JAWAHIR FOR EGSUZ PORT (TT2500044)

	if($scope.olddepartureReport.tiresOnDeck != $scope.departureReport.tiresOnDeck){      
	    $scope.showTiresOnDeck = true;
	}
	
	// ADDED BY JAWAHIR FOR EGYPT PORTS (TT2500064)

	if($scope.olddepartureReport.berthToBerthShifting != $scope.departureReport.berthToBerthShifting){      
	    $scope.showBerthToBerthShifting = true;
	}
	if($scope.olddepartureReport.bunkerSupplyDate != $scope.departureReport.bunkerSupplyDate){ 
	    $scope.showbunkerSupplyDate = true; 
	}
	if($scope.olddepartureReport.bunkerSupplyFoQty != $scope.departureReport.bunkerSupplyFoQty){ 
	    $scope.showbunkerSupplyFoQty = true; 
	}
	if($scope.olddepartureReport.bunkerSupplyDoQty != $scope.departureReport.bunkerSupplyDoQty){ 
	    $scope.showbunkerSupplyDoQty = true; 
	}

	if($scope.olddepartureReport.vesselReadyForSail != $scope.departureReport.vesselReadyForSail){ 
	    $scope.showvesselReadyForSail = true; 
	}
	if($scope.olddepartureReport.vesselReadyForSailFoQty != $scope.departureReport.vesselReadyForSailFoQty){ 
	    $scope.showvesselReadyForSailFoQty = true; 
	}
	if($scope.olddepartureReport.vesselReadyForSailDoQty != $scope.departureReport.vesselReadyForSailDoQty){ 
	    $scope.showvesselReadyForSailDoQty = true; 
	}

	if($scope.olddepartureReport.pobForSailing != $scope.departureReport.pobForSailing){ 
	    $scope.showpobForSailing = true; 
	}
	if($scope.olddepartureReport.pobForSailingFoQty != $scope.departureReport.pobForSailingFoQty){ 
	    $scope.showpobForSailingFoQty = true; 
	}
	if($scope.olddepartureReport.pobForSailingDoQty != $scope.departureReport.pobForSailingDoQty){ 
	    $scope.showpobForSailingDoQty = true; 
	}

	if($scope.olddepartureReport.vesselUnberthed != $scope.departureReport.vesselUnberthed){ 
	    $scope.showvesselUnberthed = true; 
	}
	if($scope.olddepartureReport.vesselUnberthedFoQty != $scope.departureReport.vesselUnberthedFoQty){ 
	    $scope.showvesselUnberthedFoQty = true; 
	}
	if($scope.olddepartureReport.vesselUnberthedDoQty != $scope.departureReport.vesselUnberthedDoQty){ 
	    $scope.showvesselUnberthedDoQty = true; 
	}

	if($scope.olddepartureReport.bospDate != $scope.departureReport.bospDate){ 
	    $scope.showbospDate = true; 
	}
	if($scope.olddepartureReport.bospFoQty != $scope.departureReport.bospFoQty){ 
	    $scope.showbospFoQty = true; 
	}
	if($scope.olddepartureReport.bospDoQty != $scope.departureReport.bospDoQty){ 
	    $scope.showbospDoQty = true; 
	}

	// END
    
    if($scope.olddepartureReport.pilotHrs != $scope.departureReport.pilotHrs){      
        $scope.showpilotHrs =true;
    }
    if($scope.olddepartureReport.moorBoattHrs != $scope.departureReport.moorBoattHrs){      
        $scope.showmoorBoattHrs =true;
    }
    if($scope.olddepartureReport.onDeck != $scope.departureReport.onDeck){      
        $scope.showonDeck =true;
    }
    if($scope.olddepartureReport.underDeck != $scope.departureReport.underDeck){      
        $scope.showunderDeck =true;
    }
    if($scope.olddepartureReport.numOfBerth != $scope.departureReport.numOfBerth){      
        $scope.shownumOfBerth =true;
    }
    
    if($scope.olddepartureReport.shifting != $scope.departureReport.shifting){      
        $scope.showShifting = true;
    }
    if($scope.olddepartureReport.additionalShifting != $scope.departureReport.additionalShifting){      
        $scope.showAdditionalShifting = true;
    }
//    if($scope.olddepartureReport.dardanellesPassage != $scope.departureReport.dardanellesPassage){      
//        $scope.showDardanellesPassage = true;
//    }
    if($scope.olddepartureReport.tugServiceWithoutShipAid != $scope.departureReport.tugServiceWithoutShipAid){      
        $scope.showTugServiceWithoutShipAid = true;
    }
    if($scope.olddepartureReport.tugPushing != $scope.departureReport.tugPushing){      
        $scope.showTugPushing = true;
    }
    if($scope.olddepartureReport.tugOvertime != $scope.departureReport.tugOvertime){      
        $scope.showTugOvertime = true;
    }
    
    //  ADDED BY SUNDAR FOR INCCU PORT [INCCU port Report - Update]
    
    if($scope.olddepartureReport.doubleBanging != $scope.departureReport.doubleBanging){      
        $scope.showDoubleBanging = true;
    }
    if($scope.olddepartureReport.nsdIdleBerthDate != $scope.departureReport.nsdIdleBerthDate){      
        $scope.showNsdIdleBerthDate =true;
    }
    if($scope.olddepartureReport.nsdIdleUnberthDate != $scope.departureReport.nsdIdleUnberthDate){      
        $scope.showNsdIdleUnberthDate =true;
    }
    
    // END
    
    // ADDED BY SUNDAR FOR ESVGO PORT (FLA & LLA - Spain Port)
    
    if($scope.olddepartureReport.lastLineAshore != $scope.departureReport.lastLineAshore){      
        $scope.showLastLineAshore =true;
    }
    
    // END
    
    // ADDED BY SUNDAR FOR PICT & SAPT PORT (ATTENDANCE FEES _ SAPT & PICT)
    
    if($scope.olddepartureReport.berthOneAndTwo != $scope.departureReport.berthOneAndTwo){      
        $scope.showBerthOneAndTwo = true;
    }
    
    // END
    
    // ADDED BY SUNDAR FOR MAAGA PORT (PORT TARIFF _ MAAGA)
    
    if($scope.olddepartureReport.departureSpeedBoatHrs != $scope.departureReport.departureSpeedBoatHrs){      
        $scope.showDepartureSpeedBoatHrs = true;
    }
    
    // END
    
    // ADDED BY SUNDAR FOR CNSHA PORT (CNSHA _ SHORE POWER CHARGES)
    
    if($scope.olddepartureReport.shorePowerUsage != $scope.departureReport.shorePowerUsage){      
        $scope.showShorePowerUsage = true;
    }
    
    // END
    
    // ADDED BY SUNDAR FOR YEHOD PORT (PORT TARIFF UPDATION _YEHOD) && (PORT TARIFF - UPDATION)
    
    if($scope.olddepartureReport.lashingUnlashingContainerCountOnHoliday != $scope.departureReport.lashingUnlashingContainerCountOnHoliday){      
        $scope.showLashingUnlashingContainerCountOnHoliday = true;
    }
    
    if($scope.olddepartureReport.lashingUnlashingContainerCountAfterMidNight != $scope.departureReport.lashingUnlashingContainerCountAfterMidNight){      
        $scope.showLashingUnlashingContainerCountAfterMidNight = true;
    }
    
    if($scope.olddepartureReport.reHatchCover != $scope.departureReport.reHatchCover){      
        $scope.showReHatchCover = true;
    }
    
    if($scope.olddepartureReport.hatchCoverMovesDuringTheHoliday != $scope.departureReport.hatchCoverMovesDuringTheHoliday){      
        $scope.showHatchCoverMovesDuringTheHoliday = true;
    }
    
    if($scope.olddepartureReport.hatchCoverMovesAfterMidNight != $scope.departureReport.hatchCoverMovesAfterMidNight){      
        $scope.showHatchCoverMovesAfterMidNight = true;
    }
    
    // END
    
    // ADDED BY SUNDAR FOR EGPSE & EGPSD PORT (PORT TARIFF UPDATION _ EGPSE,EGPSD,EGALI,EGALY & EGDAM)
    
    if($scope.olddepartureReport.motorBoatUsedDays != $scope.departureReport.motorBoatUsedDays){      
        $scope.showMotorBoatUsedDays = true;
    }
    
    // END
    
    // ADDED BY SUNDAR FOR EGPSE & EGPSD PORT (PORT TARIFF UPDATION _ EGPSE,EGPSD,EGALI,EGALY & EGDAM)
    
    if($scope.olddepartureReport.noOfGangsUsed != $scope.departureReport.noOfGangsUsed){      
        $scope.showNoOfGangsUsed = true;
    }
    
    // END
    
    // ADDED BY SUNDAR FOR IDJKT PORT (SHIP GARBAGE COST AT IDJKT)
    
    if($scope.olddepartureReport.shipGarbageVolume != $scope.departureReport.shipGarbageVolume){      
        $scope.showShipGarbageVolume = true;
    }
    
    // END
    
    if(($scope.olddepartureReport.bunkerSupplyDate || "") != ($scope.departureReport.bunkerSupplyDate || "")){ $scope.showbunkerSupplyDate = true; }
    if(($scope.olddepartureReport.bunkerSupplyFoQty || "") != ($scope.departureReport.bunkerSupplyFoQty || "")){ $scope.showbunkerSupplyFoQty = true; }
    if(($scope.olddepartureReport.bunkerSupplyDoQty || "") != ($scope.departureReport.bunkerSupplyDoQty || "")){ $scope.showbunkerSupplyDoQty = true; }

    if(($scope.olddepartureReport.vesselReadyForSailFoQty || "") != ($scope.departureReport.vesselReadyForSailFoQty || "")){ $scope.showvesselReadyForSailFoQty = true; }
    if(($scope.olddepartureReport.vesselReadyForSailDoQty || "") != ($scope.departureReport.vesselReadyForSailDoQty || "")){ $scope.showvesselReadyForSailDoQty = true; }

    if(($scope.olddepartureReport.pobForSailingFoQty || "") != ($scope.departureReport.pobForSailingFoQty || "")){ $scope.showpobForSailingFoQty = true; }
    if(($scope.olddepartureReport.pobForSailingDoQty || "") != ($scope.departureReport.pobForSailingDoQty || "")){ $scope.showpobForSailingDoQty = true; }

    if(($scope.olddepartureReport.vesselUnberthedFoQty || "") != ($scope.departureReport.vesselUnberthedFoQty || "")){ $scope.showvesselUnberthedFoQty = true; }
    if(($scope.olddepartureReport.vesselUnberthedDoQty || "") != ($scope.departureReport.vesselUnberthedDoQty || "")){ $scope.showvesselUnberthedDoQty = true; }

    if(($scope.olddepartureReport.bospDate || "") != ($scope.departureReport.bospDate || "")){ $scope.showbospDate = true; }
    if(($scope.olddepartureReport.bospFoQty || "") != ($scope.departureReport.bospFoQty || "")){ $scope.showbospFoQty = true; }
    if(($scope.olddepartureReport.bospDoQty || "") != ($scope.departureReport.bospDoQty || "")){ $scope.showbospDoQty = true; }
    
    // Additional Mandatory Tug Used 
    
    if($scope.olddepartureReport.additionalTugUsed != $scope.departureReport.additionalTugUsed){      
        $scope.showAdditionalTugUsed = true;
    }
    
    if($scope.olddepartureReport.tugsMand.mandTugsUsed != $scope.departureReport.tugsMand.mandTugsUsed){      
        $scope.showmandTugsUsed = true;
    }
    
    if($scope.olddepartureReport.tugsMand.isBowThrustOpr != $scope.departureReport.tugsMand.isBowThrustOpr){      
        $scope.showisBowThrustOpr = true;
    }
    
    if($scope.olddepartureReport.tugsMand.bowThrustUsed != $scope.departureReport.tugsMand.bowThrustUsed){      
        $scope.showbowThrustUsed = true;
    }
    
    if($scope.olddepartureReport.tugsMand.mandRemarks != $scope.departureReport.tugsMand.mandRemarks){      
        $scope.showmandRemarks = true;
    }
    
    
    // END
    
 for(var i=0;i<$scope.oldbunkerTypeList.length;i++){
        
        
        if($scope.oldbunkerTypeList[i].bunkerReceived != $scope.bunkerTypeList[i].bunkerReceived){            
           
            if($scope.bunkerTypeList[i].bunkerDescription == 'Fuel Oil'){
                $scope.showreceivedfuelquantityRate = true;    
            } 
            
            if($scope.bunkerTypeList[i].bunkerDescription == 'Gas Oil'){
                $scope.showreceivedgasquantityRate = true;    
            } 
            
            if($scope.bunkerTypeList[i].bunkerDescription == 'Fresh Water'){
                $scope.showreceivedwaterquantityRate = true;    
            } 
            
            if($scope.bunkerTypeList[i].bunkerDescription == 'Miscellaneous'){
                $scope.showreceivedmiscellaneousquantityRate = true;    
            } 
            
            if($scope.bunkerTypeList[i].bunkerDescription == 'FO BARGING FEE'){
                $scope.showreceivedfobargingquantityrate = true;    
            } 
            
            if($scope.bunkerTypeList[i].bunkerDescription == 'GO BARGING FEE'){
                $scope.showreceivedgobargingquantityrate = true;    
            } 
            
            if($scope.bunkerTypeList[i].bunkerDescription == 'Artillery'){
                $scope.showreceivedartilleryquantityRate = true;    
            } 
            
            if($scope.bunkerTypeList[i].bunkerDescription == 'Industrial'){
                $scope.showreceivedindustrialquantityrate = true;    
            } 
                 
            
            if($scope.bunkerTypeList[i].bunkerDescription == 'LS Fuel Oil'){
                $scope.showreceivedlsFuelOilquantityRate = true;    
            } 
            
            if($scope.bunkerTypeList[i].bunkerDescription == 'LSMGO'){
                $scope.showreceivedLSMGOquantityRate = true;    
            } 
            
            if($scope.bunkerTypeList[i].bunkerDescription == 'HSFO'){
                $scope.showreceivedHSFOquantityRate = true;    
            } 
            
            if($scope.bunkerTypeList[i].bunkerDescription == 'VLSFO'){
                $scope.showreceivedVLSFOquantityRate = true;    
            } 
            
             
        }
    }
 
 for(var i=0;i<$scope.oldbunkerTypeList.length;i++){
     
     
     if($scope.oldbunkerTypeList[i].robArrival != $scope.bunkerTypeList[i].robArrival){            
        
         if($scope.bunkerTypeList[i].bunkerDescription == 'Fuel Oil'){
             $scope.showrobArrivalfuelquantityRate = true;    
         } 
         
         if($scope.bunkerTypeList[i].bunkerDescription == 'Gas Oil'){
             $scope.showrobArrivalgasquantityRate = true;    
         } 
         
         if($scope.bunkerTypeList[i].bunkerDescription == 'Fresh Water'){
             $scope.showrobArrivalwaterquantityRate = true;    
         } 
         
         if($scope.bunkerTypeList[i].bunkerDescription == 'Miscellaneous'){
             $scope.showrobArrivalmiscellaneousquantityRate = true;    
         } 
         
         if($scope.bunkerTypeList[i].bunkerDescription == 'FO BARGING FEE'){
             $scope.showrobArrivalfobargingquantityrate = true;    
         } 
         
         if($scope.bunkerTypeList[i].bunkerDescription == 'GO BARGING FEE'){
             $scope.showrobArrivalgobargingquantityrate = true;    
         } 
         
         if($scope.bunkerTypeList[i].bunkerDescription == 'Artillery'){
             $scope.showrobArrivalartilleryquantityRate = true;    
         } 
         
         if($scope.bunkerTypeList[i].bunkerDescription == 'Industrial'){
             $scope.showrobArrivalindustrialquantityrate = true;    
         } 
         
          
         if($scope.bunkerTypeList[i].bunkerDescription == 'LS Fuel Oil'){
             $scope.showrobArrivallsFuelOilquantityRate = true;    
         } 
         
         if($scope.bunkerTypeList[i].bunkerDescription == 'LSMGO'){
             $scope.showrobArrivalLSMGOquantityRate = true;    
         } 
         
         if($scope.bunkerTypeList[i].bunkerDescription == 'HSFO'){
             $scope.showrobArrivalHSFOquantityRate = true;    
         } 
         
         if($scope.bunkerTypeList[i].bunkerDescription == 'VLSFO'){
             $scope.showrobArrivalVLSFOquantityRate = true;    
         } 
         
          
     }
 }
 
for(var i=0;i<$scope.oldbunkerTypeList.length;i++){
     
     
     if($scope.oldbunkerTypeList[i].bunkerDeparture != $scope.bunkerTypeList[i].bunkerDeparture){            
        
         if($scope.bunkerTypeList[i].bunkerDescription == 'Fuel Oil'){
             $scope.showdeparturefuelquantityRate = true;    
         } 
         
         if($scope.bunkerTypeList[i].bunkerDescription == 'Gas Oil'){
             $scope.showdeparturegasquantityRate = true;    
         } 
         
         if($scope.bunkerTypeList[i].bunkerDescription == 'Fresh Water'){
             $scope.showdeparturewaterquantityRate = true;    
         } 
         
         if($scope.bunkerTypeList[i].bunkerDescription == 'Miscellaneous'){
             $scope.showdeparturemiscellaneousquantityRate = true;    
         } 
         
         if($scope.bunkerTypeList[i].bunkerDescription == 'FO BARGING FEE'){
             $scope.showdeparturefobargingquantityrate = true;    
         } 
         
         if($scope.bunkerTypeList[i].bunkerDescription == 'GO BARGING FEE'){
             $scope.showdeparturegobargingquantityrate = true;    
         } 
         
         if($scope.bunkerTypeList[i].bunkerDescription == 'Artillery'){
             $scope.showdepartureartilleryquantityRate = true;    
         } 
         
         if($scope.bunkerTypeList[i].bunkerDescription == 'Industrial'){
             $scope.showdepartureindustrialquantityrate = true;    
         } 
                 
         
         
         if($scope.bunkerTypeList[i].bunkerDescription == 'LS Fuel Oil'){
             $scope.showdeparturelsFuelOilquantityRate = true;    
         } 
         
         if($scope.bunkerTypeList[i].bunkerDescription == 'LSMGO'){
             $scope.showdepartureLSMGOquantityRate = true;    
         } 
         
         if($scope.bunkerTypeList[i].bunkerDescription == 'HSFO'){
             $scope.showdepartureHSFOquantityRate = true;    
         } 
         
         if($scope.bunkerTypeList[i].bunkerDescription == 'VLSFO'){
             $scope.showdepartureVLSFOquantityRate = true;    
         } 
          
     }
 }
    

if($scope.olddepartureReport.usedCranes != $scope.departureReport.usedCranes){      
    $scope.showusedCranes =true;

}
if($scope.olddepartureReport.totalCraneWrkHrs != $scope.departureReport.totalCraneWrkHrs){      
    $scope.showtotalCraneWrkHrs =true;

}
if($scope.olddepartureReport.totalMoves != $scope.departureReport.totalMoves){      
    $scope.showtotalMoves =true;

}
if($scope.olddepartureReport.netProductvity != $scope.departureReport.netProductvity){      
    $scope.shownetProductvity =true;

}
if($scope.olddepartureReport.remarks != $scope.departureReport.remarks){      
    $scope.showremarks =true;

}
if($scope.olddepartureReport.estimateOverTime != $scope.departureReport.estimateOverTime){      
    $scope.showestimateOverTime =true;

}
  

if($scope.departureReport.usedCranes != null){
    
    for(var i=0;i<$scope.departureReport.craneList.length;i++){
        if($scope.olddepartureReport.craneList.length > 0 ){
            if($scope.olddepartureReport.craneList[i].craneHours != $scope.departureReport.craneList[i].craneHours){      
                $scope.departureReport.craneList[i].statushour = true;
                $scope.showStatusHour =true;
           }
           if($scope.olddepartureReport.craneList[i].craneMins != $scope.departureReport.craneList[i].craneMins){      
               $scope.departureReport.craneList[i].statusmin = true;
               $scope.showStatusMin =true;
           }
        }else if($scope.departureReport.craneList.length > 0 ){
            if($scope.departureReport.craneList[i].craneHours){             
                $scope.departureReport.craneList[i].statushour = true;
                $scope.showStatusHour =true;
            }if($scope.departureReport.craneList[i].craneMins){  
               
                $scope.departureReport.craneList[i].statusmin = true;
                $scope.showStatusMin =true;
            }
        }
        
    }
}



    
    
    
    
    
    
    
    
    
    
    
    
    
    
    if($scope.olddepartureReport.tug1Hour != $scope.departureReport.tug1Hour){      
        $scope.showtug1Hour =true;

    }if($scope.olddepartureReport.tug1Min != $scope.departureReport.tug1Min){      
        $scope.showtug1Min =true;

    }if($scope.olddepartureReport.tug2Hour != $scope.departureReport.tug2Hour){      
        $scope.showtug2Hour =true;

    }if($scope.olddepartureReport.tug2Min != $scope.departureReport.tug2Min){      
        $scope.showtug2Min =true;

    }if($scope.olddepartureReport.tug3Hour != $scope.departureReport.tug3Hour){      
        $scope.showtug3Hour =true;

    }if($scope.olddepartureReport.tug3Min != $scope.departureReport.tug3Min){      
        $scope.showtug3Min =true;

    }if($scope.olddepartureReport.tug4Hour != $scope.departureReport.tug4Hour){      
        $scope.showtug4Hour =true;

    }if($scope.olddepartureReport.tug4Min != $scope.departureReport.tug4Min){      
        $scope.showtug4Min =true;

    }if($scope.olddepartureReport.comments != $scope.departureReport.comments){      
        $scope.showcomments =true;

    }
    
    for(var i=0;i<$scope.oldbunkerTypeList.length;i++){
        
        
        if($scope.oldbunkerTypeList[i].quantityRate != $scope.bunkerTypeList[i].quantityRate){            
           
            if($scope.bunkerTypeList[i].bunkerDescription == 'Fuel Oil'){
                $scope.showfuelquantityRate = true;    
            } 
            
            if($scope.bunkerTypeList[i].bunkerDescription == 'Gas Oil'){
                $scope.showgasquantityRate = true;    
            } 
            
            if($scope.bunkerTypeList[i].bunkerDescription == 'Fresh Water'){
                $scope.showwaterquantityRate = true;    
            } 
            
            if($scope.bunkerTypeList[i].bunkerDescription == 'Miscellaneous'){
                $scope.showmiscellaneousquantityRate = true;    
            } 
            
            if($scope.bunkerTypeList[i].bunkerDescription == 'FO BARGING FEE'){
                $scope.showfobargingquantityrate = true;    
            } 
            
            if($scope.bunkerTypeList[i].bunkerDescription == 'GO BARGING FEE'){
                $scope.showgobargingquantityrate = true;    
            } 
            
            if($scope.bunkerTypeList[i].bunkerDescription == 'Artillery'){
                $scope.showartilleryquantityRate = true;    
            } 
            
            if($scope.bunkerTypeList[i].bunkerDescription == 'Industrial'){
                $scope.showindustrialquantityrate = true;    
            } 
                    
            
             
        }
    }
    
  //check Condition duplicate Ends
    
    $scope.confirm = function(){
      //  if($scope.showdepartureDate == true || $scope.showcommencedLoading == true || $scope.showcompletedLoading == true || $scope.showcommencedDischarge == true || $scope.showpobForSailing == true || $scope.showvesselReadyForSail == true || $scope.showcompletedDischarge == true || $scope.showcosp == true || $scope.showvesselUnberthed == true || $scope.showsailingDelayHrs == true || $scope.showsailingDelayMin == true || $scope.showvesselRelatedHrs == true || $scope.showvesselRelatedMin == true || $scope.showoperationalDelayHrs == true || $scope.showoperationalDelayMins == true || $scope.showtug1Hour == true || $scope.showtug1Min == true || $scope.showportStayHours == true || $scope.showportStayMins == true || $scope.showdftAft == true || $scope.showdftFwd == true || $scope.showetaNextPort == true || $scope.showspeed == true || $scope.showmiscellaneousCost == true || $scope.showhatchCoverMoves == true || $scope.showtotalHatchCoverMoves == true || $scope.shownextport == true || $scope.showgearBox == true || $scope.showgearBox20 == true || $scope.showgearBox40 == true || $scope.showancillaries == true || $scope.showslotLoss == true || $scope.showfoConsumpionQty == true || $scope.showgoConsumptionQty == true || $scope.showfuelSuppliedDate == true || $scope.showfoSuppliedQty == true || $scope.showfoSuppliedRate == true || $scope.showgoSuppliedQty == true || $scope.showgoSuppliedRate == true || $scope.showpilotHrs == true || $scope.showmoorBoattHrs == true || $scope.showonDeck == true || $scope.showunderDeck == true || $scope.shownumOfBerth == true || $scope.showtug1Hour == true || $scope.showtug1Min == true || $scope.showtug2Hour == true || $scope.showtug2Min == true || $scope.showtug3Hour == true || $scope.showtug3Min == true || $scope.showtug4Hour == true || $scope.showtug4Min == true || $scope.showlsFoqty == true || $scope.showlsFoRate == true || $scope.showlsMgoQty == true || $scope.showlsMgoRate == true || $scope.showhsFoQty == true || $scope.showhsFoRate == true || $scope.showvlsFoQty == true || $scope.showvlsFoRate == true || $scope.showNoOfPilotage == true || $scope.showHkgTugInTime == true || $scope.showHkgTugOutTime == true || $scope.showDieselPrice == true || $scope.showBunkerAdjHours == true || $scope.showLashingUnlashing == true || $scope.showNmOverTenMiles == true || $scope.showCraneOtHours == true || $scope.showSuezCanalTransitCharges == true || $scope.showNoOfWatchman == true || $scope.showNoOfShift == true || $scope.showCustomsOvertimeHrsLoading == true || $scope.showCustomsOvertimeHrsDischarge == true || $scope.showLashingUnlashingEmptyCont == true || $scope.showLashingUnlashingFullCont == true || $scope.showItt20Container == true || $scope.showItt40Container == true || $scope.showItt45Container == true || $scope.showIttEmpty20Container == true || $scope.showIttEmpty40Container == true || $scope.showreceivedfuelquantityRate == true || $scope.showreceivedgasquantityRate == true || $scope.showreceivedwaterquantityRate == true || $scope.showreceivedmiscellaneousquantityRate == true || $scope.showreceivedfobargingquantityrate == true || $scope.showreceivedgobargingquantityrate == true || $scope.showreceivedartilleryquantityRate == true || $scope.showreceivedindustrialquantityrate == true || $scope.showreceivedlsFuelOilquantityRate == true || $scope.showreceivedLSMGOquantityRate == true || $scope.showreceivedHSFOquantityRate == true || $scope.showreceivedVLSFOquantityRate== true || $scope.showrobArrivalfuelquantityRate == true || $scope.showrobArrivalgasquantityRate == true || $scope.showrobArrivalwaterquantityRate == true || $scope.showrobArrivalmiscellaneousquantityRate == true || $scope.showrobArrivalfobargingquantityrate == true || $scope.showrobArrivalgobargingquantityrate == true || $scope.showrobArrivalartilleryquantityRate == true || $scope.showrobArrivalindustrialquantityrate == true || $scope.showrobArrivallsFuelOilquantityRate == true || $scope.showrobArrivalLSMGOquantityRate == true || $scope.showrobArrivalHSFOquantityRate == true || $scope.showrobArrivalVLSFOquantityRate== true || $scope.showdeparturefuelquantityRate == true || $scope.showdeparturegasquantityRate == true || $scope.showdeparturewaterquantityRate == true || $scope.showdeparturemiscellaneousquantityRate == true || $scope.showdeparturefobargingquantityrate == true || $scope.showdeparturegobargingquantityrate == true || $scope.showdepartureartilleryquantityRate == true || $scope.showdepartureindustrialquantityrate == true || $scope.showdeparturelsFuelOilquantityRate == true || $scope.showdepartureLSMGOquantityRate == true || $scope.showdepartureHSFOquantityRate == true || $scope.showdepartureVLSFOquantityRate== true || $scope.showusedCranes == true || $scope.showtotalCraneWrkHrs == true || $scope.showtotalMoves == true || $scope.shownetProductvity == true || $scope.showremarks == true || $scope.showestimateOverTime == true || $scope.showStatusHour == true || $scope.showStatusMin == true || $scope.showShifting == true || $scope.showAdditionalShifting == true || $scope.showTugServiceWithoutShipAid == true || $scope.showTugPushing == true || $scope.showTugOvertime == true || $scope.showDoubleBanging == true || $scope.showNsdIdleBerthDate == true || $scope.showNsdIdleUnberthDate == true || $scope.showLastLineAshore == true || $scope.showBerthOneAndTwo == true || $scope.showDepartureSpeedBoatHrs == true || $scope.showShorePowerUsage == true || $scope.showLashingUnlashingContainerCountOnHoliday == true || $scope.showReHatchCover == true || $scope.showAdditionalTugUsed == true || $scope.showMotorBoatUsedDays == true || $scope.showLashingUnlashingContainerCountAfterMidNight == true || $scope.showHatchCoverMovesDuringTheHoliday == true || $scope.showHatchCoverMovesAfterMidNight == true || $scope.showNoOfGangsUsed == true || $scope.showNumberOfMarineEventAlert == true || $scope.showShipGarbageVolume == true || $scope.showNumberOfRopesUsed == true || $scope.showTotalOilConsumption == true || $scope.showScnt == true || $scope.showSdrRate == true || $scope.showTiresOnDeck == true || $scope.showBerthToBerthShifting == true || $scope.showHatchCoverCbmM3 == true || $scope.showFuelPriceForMgo == true || $scope.showLashingUnlashingCtnr == true  || $scope.showHatchCoverOvertimeShift == true || $scope.showNoOfOvertimeHatchesShift1 == true || $scope.showNoOfOvertimeHatchesShift2 == true || $scope.showNoOfOvertimeHatchesShift3 == true || $scope.showNoOfOvertimeHatchesShift4 == true){ // $scope.showDardanellesPassage == true ||
//        if( $scope.showcommencedLoading == true || $scope.showcompletedLoading == true || $scope.showcommencedDischarge == true || $scope.showpobForSailing == true || $scope.showvesselReadyForSail == true || $scope.showcompletedDischarge == true ||  $scope.showvesselUnberthed == true || $scope.showsailingDelayHrs == true || $scope.showsailingDelayMin == true || $scope.showvesselRelatedHrs == true || $scope.showvesselRelatedMin == true || $scope.showoperationalDelayHrs == true || $scope.showoperationalDelayMins == true || $scope.showtug1Hour == true || $scope.showtug1Min == true || $scope.showportStayHours == true || $scope.showportStayMins == true || $scope.showdftAft == true || $scope.showdftFwd == true || $scope.showetaNextPort == true || $scope.showspeed == true || $scope.showmiscellaneousCost == true || $scope.showhatchCoverMoves == true || $scope.showtotalHatchCoverMoves == true || $scope.shownextport == true || $scope.showgearBox == true || $scope.showgearBox20 == true || $scope.showgearBox40 == true || $scope.showancillaries == true || $scope.showslotLoss == true || $scope.showfoConsumpionQty == true || $scope.showgoConsumptionQty == true || $scope.showfuelSuppliedDate == true || $scope.showfoSuppliedQty == true || $scope.showfoSuppliedRate == true || $scope.showgoSuppliedQty == true || $scope.showgoSuppliedRate == true || $scope.showpilotHrs == true || $scope.showmoorBoattHrs == true || $scope.showonDeck == true || $scope.showunderDeck == true || $scope.shownumOfBerth == true || $scope.showtug1Hour == true || $scope.showtug1Min == true || $scope.showtug2Hour == true || $scope.showtug2Min == true || $scope.showtug3Hour == true || $scope.showtug3Min == true || $scope.showtug4Hour == true || $scope.showtug4Min == true || $scope.showlsFoqty == true || $scope.showlsFoRate == true || $scope.showlsMgoQty == true || $scope.showlsMgoRate == true || $scope.showhsFoQty == true || $scope.showhsFoRate == true || $scope.showvlsFoQty == true || $scope.showvlsFoRate == true || $scope.showNoOfPilotage == true || $scope.showHkgTugInTime == true || $scope.showHkgTugOutTime == true || $scope.showDieselPrice == true || $scope.showBunkerAdjHours == true || $scope.showLashingUnlashing == true || $scope.showNmOverTenMiles == true || $scope.showCraneOtHours == true || $scope.showSuezCanalTransitCharges == true || $scope.showNoOfWatchman == true || $scope.showNoOfShift == true || $scope.showCustomsOvertimeHrsLoading == true || $scope.showCustomsOvertimeHrsDischarge == true || $scope.showLashingUnlashingEmptyCont == true || $scope.showLashingUnlashingFullCont == true || $scope.showItt20Container == true || $scope.showItt40Container == true || $scope.showItt45Container == true || $scope.showIttEmpty20Container == true || $scope.showIttEmpty40Container == true || $scope.showreceivedfuelquantityRate == true || $scope.showreceivedgasquantityRate == true || $scope.showreceivedwaterquantityRate == true || $scope.showreceivedmiscellaneousquantityRate == true || $scope.showreceivedfobargingquantityrate == true || $scope.showreceivedgobargingquantityrate == true || $scope.showreceivedartilleryquantityRate == true || $scope.showreceivedindustrialquantityrate == true || $scope.showreceivedlsFuelOilquantityRate == true || $scope.showreceivedLSMGOquantityRate == true || $scope.showreceivedHSFOquantityRate == true || $scope.showreceivedVLSFOquantityRate== true || $scope.showrobArrivalfuelquantityRate == true || $scope.showrobArrivalgasquantityRate == true || $scope.showrobArrivalwaterquantityRate == true || $scope.showrobArrivalmiscellaneousquantityRate == true || $scope.showrobArrivalfobargingquantityrate == true || $scope.showrobArrivalgobargingquantityrate == true || $scope.showrobArrivalartilleryquantityRate == true || $scope.showrobArrivalindustrialquantityrate == true || $scope.showrobArrivallsFuelOilquantityRate == true || $scope.showrobArrivalLSMGOquantityRate == true || $scope.showrobArrivalHSFOquantityRate == true || $scope.showrobArrivalVLSFOquantityRate== true || $scope.showdeparturefuelquantityRate == true || $scope.showdeparturegasquantityRate == true || $scope.showdeparturewaterquantityRate == true || $scope.showdeparturemiscellaneousquantityRate == true || $scope.showdeparturefobargingquantityrate == true || $scope.showdeparturegobargingquantityrate == true || $scope.showdepartureartilleryquantityRate == true || $scope.showdepartureindustrialquantityrate == true || $scope.showdeparturelsFuelOilquantityRate == true || $scope.showdepartureLSMGOquantityRate == true || $scope.showdepartureHSFOquantityRate == true || $scope.showdepartureVLSFOquantityRate== true || $scope.showusedCranes == true || $scope.showtotalCraneWrkHrs == true || $scope.showtotalMoves == true || $scope.shownetProductvity == true || $scope.showremarks == true || $scope.showestimateOverTime == true || $scope.showStatusHour == true || $scope.showStatusMin == true || $scope.showShifting == true || $scope.showAdditionalShifting == true || $scope.showTugServiceWithoutShipAid == true || $scope.showTugPushing == true || $scope.showTugOvertime == true || $scope.showDoubleBanging == true || $scope.showNsdIdleBerthDate == true || $scope.showNsdIdleUnberthDate == true || $scope.showLastLineAshore == true || $scope.showBerthOneAndTwo == true || $scope.showDepartureSpeedBoatHrs == true || $scope.showShorePowerUsage == true || $scope.showLashingUnlashingContainerCountOnHoliday == true || $scope.showReHatchCover == true || $scope.showAdditionalTugUsed == true || $scope.showMotorBoatUsedDays == true || $scope.showLashingUnlashingContainerCountAfterMidNight == true || $scope.showHatchCoverMovesDuringTheHoliday == true || $scope.showHatchCoverMovesAfterMidNight == true || $scope.showNoOfGangsUsed == true || $scope.showNumberOfMarineEventAlert == true || $scope.showShipGarbageVolume == true || $scope.showNumberOfRopesUsed == true || $scope.showTotalOilConsumption == true || $scope.showScnt == true || $scope.showSdrRate == true || $scope.showTiresOnDeck == true || $scope.showBerthToBerthShifting == true || $scope.showHatchCoverCbmM3 == true || $scope.showFuelPriceForMgo == true || $scope.showLashingUnlashingCtnr == true  || $scope.showHatchCoverOvertimeShift == true || $scope.showNoOfOvertimeHatchesShift1 == true || $scope.showNoOfOvertimeHatchesShift2 == true || $scope.showNoOfOvertimeHatchesShift3 == true || $scope.showNoOfOvertimeHatchesShift4 == true){ // $scope.showDardanellesPassage == true ||
    	if( $scope.showcommencedLoading == true || $scope.showcompletedLoading == true || $scope.showcommencedDischarge == true || $scope.showpobForSailing == true || $scope.showvesselReadyForSail == true || $scope.showcompletedDischarge == true ||  $scope.showvesselUnberthed == true || $scope.showsailingDelayHrs == true || $scope.showsailingDelayMin == true || $scope.showvesselRelatedHrs == true || $scope.showvesselRelatedMin == true || $scope.showoperationalDelayHrs == true || $scope.showoperationalDelayMins == true || $scope.showtug1Hour == true || $scope.showtug1Min == true || $scope.showportStayHours == true || $scope.showportStayMins == true || $scope.showdftAft == true || $scope.showdftFwd == true || $scope.showetaNextPort == true || $scope.showspeed == true || $scope.showmiscellaneousCost == true || $scope.showhatchCoverMoves == true || $scope.showtotalHatchCoverMoves == true || $scope.shownextport == true || $scope.showgearBox == true || $scope.showgearBox20 == true || $scope.showgearBox40 == true || $scope.showancillaries == true || $scope.showslotLoss == true || $scope.showfoConsumpionQty == true || $scope.showgoConsumptionQty == true || $scope.showfuelSuppliedDate == true || $scope.showfoSuppliedQty == true || $scope.showfoSuppliedRate == true || $scope.showgoSuppliedQty == true || $scope.showgoSuppliedRate == true || $scope.showpilotHrs == true || $scope.showmoorBoattHrs == true || $scope.showonDeck == true || $scope.showunderDeck == true || $scope.shownumOfBerth == true || $scope.showtug1Hour == true || $scope.showtug1Min == true || $scope.showtug2Hour == true || $scope.showtug2Min == true || $scope.showtug3Hour == true || $scope.showtug3Min == true || $scope.showtug4Hour == true || $scope.showtug4Min == true || $scope.showlsFoqty == true || $scope.showlsFoRate == true || $scope.showlsMgoQty == true || $scope.showlsMgoRate == true || $scope.showhsFoQty == true || $scope.showhsFoRate == true || $scope.showvlsFoQty == true || $scope.showvlsFoRate == true || $scope.showNoOfPilotage == true || $scope.showHkgTugInTime == true || $scope.showHkgTugOutTime == true || $scope.showDieselPrice == true || $scope.showBunkerAdjHours == true || $scope.showLashingUnlashing == true || $scope.showNmOverTenMiles == true || $scope.showCraneOtHours == true || $scope.showSuezCanalTransitCharges == true || $scope.showNoOfWatchman == true || $scope.showNoOfShift == true || $scope.showCustomsOvertimeHrsLoading == true || $scope.showCustomsOvertimeHrsDischarge == true || $scope.showLashingUnlashingEmptyCont == true || $scope.showLashingUnlashingFullCont == true || $scope.showItt20Container == true || $scope.showItt40Container == true || $scope.showItt45Container == true || $scope.showIttEmpty20Container == true || $scope.showIttEmpty40Container == true || $scope.showreceivedfuelquantityRate == true || $scope.showreceivedgasquantityRate == true || $scope.showreceivedwaterquantityRate == true || $scope.showreceivedmiscellaneousquantityRate == true || $scope.showreceivedfobargingquantityrate == true || $scope.showreceivedgobargingquantityrate == true || $scope.showreceivedartilleryquantityRate == true || $scope.showreceivedindustrialquantityrate == true || $scope.showreceivedlsFuelOilquantityRate == true || $scope.showreceivedLSMGOquantityRate == true || $scope.showreceivedHSFOquantityRate == true || $scope.showreceivedVLSFOquantityRate== true || $scope.showrobArrivalfuelquantityRate == true || $scope.showrobArrivalgasquantityRate == true || $scope.showrobArrivalwaterquantityRate == true || $scope.showrobArrivalmiscellaneousquantityRate == true || $scope.showrobArrivalfobargingquantityrate == true || $scope.showrobArrivalgobargingquantityrate == true || $scope.showrobArrivalartilleryquantityRate == true || $scope.showrobArrivalindustrialquantityrate == true || $scope.showrobArrivallsFuelOilquantityRate == true || $scope.showrobArrivalLSMGOquantityRate == true || $scope.showrobArrivalHSFOquantityRate == true || $scope.showrobArrivalVLSFOquantityRate== true || $scope.showdeparturefuelquantityRate == true || $scope.showdeparturegasquantityRate == true || $scope.showdeparturewaterquantityRate == true || $scope.showdeparturemiscellaneousquantityRate == true || $scope.showdeparturefobargingquantityrate == true || $scope.showdeparturegobargingquantityrate == true || $scope.showdepartureartilleryquantityRate == true || $scope.showdepartureindustrialquantityrate == true || $scope.showdeparturelsFuelOilquantityRate == true || $scope.showdepartureLSMGOquantityRate == true || $scope.showdepartureHSFOquantityRate == true || $scope.showdepartureVLSFOquantityRate== true || $scope.showusedCranes == true || $scope.showtotalCraneWrkHrs == true || $scope.showtotalMoves == true || $scope.shownetProductvity == true || $scope.showremarks == true || $scope.showestimateOverTime == true || $scope.showStatusHour == true || $scope.showStatusMin == true || $scope.showShifting == true || $scope.showAdditionalShifting == true || $scope.showTugServiceWithoutShipAid == true || $scope.showTugPushing == true || $scope.showTugOvertime == true || $scope.showDoubleBanging == true || $scope.showNsdIdleBerthDate == true || $scope.showNsdIdleUnberthDate == true || $scope.showLastLineAshore == true || $scope.showBerthOneAndTwo == true || $scope.showDepartureSpeedBoatHrs == true || $scope.showShorePowerUsage == true || $scope.showLashingUnlashingContainerCountOnHoliday == true || $scope.showReHatchCover == true || $scope.showAdditionalTugUsed == true || $scope.showMotorBoatUsedDays == true || $scope.showLashingUnlashingContainerCountAfterMidNight == true || $scope.showHatchCoverMovesDuringTheHoliday == true || $scope.showHatchCoverMovesAfterMidNight == true || $scope.showNoOfGangsUsed == true || $scope.showNumberOfMarineEventAlert == true || $scope.showShipGarbageVolume == true || $scope.showNumberOfRopesUsed == true || $scope.showTotalOilConsumption == true || $scope.showScnt == true || $scope.showSdrRate == true || $scope.showTiresOnDeck == true || $scope.showBerthToBerthShifting == true || $scope.showHatchCoverCbmM3 == true || $scope.showFuelPriceForMgo == true || $scope.showLashingUnlashingCtnr == true  || $scope.showHatchCoverOvertimeShift == true || $scope.showNoOfOvertimeHatchesShift1 == true || $scope.showNoOfOvertimeHatchesShift2 == true || $scope.showNoOfOvertimeHatchesShift3 == true || $scope.showNoOfOvertimeHatchesShift4 == true || $scope.showbunkerSupplyDate == true || $scope.showbunkerSupplyFoQty == true || $scope.showbunkerSupplyDoQty == true || $scope.showvesselReadyForSailFoQty == true || $scope.showvesselReadyForSailDoQty == true || $scope.showpobForSailingFoQty == true || $scope.showpobForSailingDoQty == true || $scope.showvesselUnberthedFoQty == true || $scope.showvesselUnberthedDoQty == true || $scope.showbospDate == true || $scope.showbospFoQty == true || $scope.showbospDoQty == true){
			$scope.departureReport.tugsMand = $scope.tugsMand;
         
            $http.post('app/operations/departurereport/savecr', $scope.departureReport).success(function(result) {
                if (result.success == false) {
                    $scope.saveClick=false;
                    logger.logError(result.message);
                    ngDialog.close();
                    
                } else {
                    
                    result.departureId = result.getDepartureId;
                    result.departureDetailCrId = result.departureDesDetailCrId;
                    $scope.pathFile = false;
                    
                    if ($scope.files.length > 0) {
                        if($scope.files != ""){
                                    angular.forEach($scope.files, function(files, index) {
                                        if($scope.pathFile){
                                            $scope.pathFile = true;
                                        }
                                        var frmData = new FormData();
                                        frmData.append("file", files.file);
                                        frmData.append("departureId", result.departureId);
                                        frmData.append("departureDetailCrId", result.departureDetailCrId);
                                        frmData.append("description", files.description);
                                        frmData.append("fileIndex", files.index);
                                        frmData.append("pathFile", $scope.pathFile);
                                        $.ajax({
                                            type : "POST",
                                            url :  "app/operations/departurereport/miscUploadfileCr",
                                            data : frmData,
                                            contentType : false,
                                            processData : false,
                                            success : function(result) {    
                                                console.log("imagePath",result);
                                                $scope.csaLogo.push(result.fullPath);
                                                //$scope.csaLogo.push(result.fileName);
                                                console.log($scope.csaLogo);
                                                if (result.success) {
                                                    
                                                } else {
                                                    logger.logError("Fail to Upload");
                                                }
                                            
                                            }
                                        
                                        }); 
                                        
                                        if(!$scope.pathFile){
                                            $scope.pathFile = true;
                                        }
                                    });
                                   
                        }else{
                            logger.logError("Upload file should not empty");
                        } 
                       }
                    
                    $scope.saveClick=false;
                    logger.logSuccess("Vessel Departure Report for Voyage - " + $scope.departureReport.voyageId + " Port - " + $scope.departureReport.port + " saved successfully.");
                    $scope.departureReport.crreqid = result.crreqid;
                    $http.post('app/operations/departurereport/sendMail',$scope.departureReport).success(function(result) {
                        
                    });
                    $scope.cancel();
                }
                
                ngDialog.close();
            }).error(function(data) {
                console.log("data" + data);

            });
        }else{
            logger.logError('Please Make Any One Of The Field Correction To Raise The CR Request!!'); 
            $scope.saveClick=false; 
        }
    }
    
//$scope.uploadfiles = function(){
//        
//        var fileExtension;
//        var frmData = new FormData();
//        if ($scope.files != undefined && $scope.files!=null && $scope.files!='' && $scope.files.length>0) {
//              for(var i=0;i<$scope.files.length;i++){
//                  if($scope.files[i]!=undefined){
//                       var imgfile =  $scope.files[i];
//                          fileExtension = imgfile.name;
//                          frmData.append("file",imgfile);
//                  }
//              }
//              var fName = [];
//              fName = fileExtension.toLowerCase().split(".");
//              if (fName[fName.length - 1] == "jpg" || fName[fName.length - 1] == "png" || fName[fName.length - 1] == "jpeg" || fName[fName.length - 1] == "exif"
//                    || fName[fName.length - 1] == "tiff" || fName[fName.length - 1] == "gif" || fName[fName.length - 1] == "bmp" || fName[fName.length - 1] == "ppm"
//                    || fName[fName.length - 1] == "pgm" || fName[fName.length - 1] == "pbm" || fName[fName.length - 1] == "pdf" || fName[fName.length - 1] == "Pdf" || fName[fName.length - 1] == "xlsx") {
//              } else {
//                 logger.logError("Please Choose a Image or Valid Image");
//              }
//              debugger;
//              $.ajax({type : "POST",
//                      url : "app/operations/departurereport/uploadFile",
//                      data : frmData,
//                      contentType : false,
//                      processData : false,
//                      success : function(result) {
//                      debugger;
//                      console.log(result);
//                       if (result.success) {} 
//                       else {
//                        logger.logError("Fail to Upload");
//                       }
//                     }
//                    });
//         } else {}
//     }
    
    $scope.closePopup = function(){
        ngDialog.close();
        $scope.saveClick=false;
    }
});
