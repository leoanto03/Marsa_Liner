'use strict';
app.controller('itsupportlistctrl', function($scope, $rootScope, $http,$location, logger, utilsService, ngDialog, $state, sharedProperties,$window, $stateParams,$timeout) {
	console.log('[ITSupport] list controller loaded — build 20260504i');

	$scope.pageCounters = [ 14, 16, 17, 18, 150, 500, 1000 ];
    $scope.dataLoopCount = 0;
    $scope.from = 0;
    $scope.to = 100;
    $scope.itemsByPage = 20;
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.formCodeList = [];
    $scope.employeeList = [];
    $scope.tableNameList = [];
    $scope.raisedByList = [];
    $scope.assignedToList = [];
    $scope.isDisplay = true;
    $scope.superUserflag = false;

    $scope.itSupport = {
    		raisedBy:'',
    		status:'',
    		fromDate:'',
    		toDate:'',
            assignedTo:'',
            issueType:''
    	}
    	
    $scope.popupDescription = '';
    $scope.showWorklogView = false;
    $scope.worklogViewRows = [];
    $scope.worklogViewTicket = '';

    $scope.viewWorklog = function(item) {
        $scope.worklogViewTicket = item.ticketNumber;
        $scope.worklogViewRows = [];
        $scope.showWorklogView = true;
        $http.get('api/ITSupport/edit?supportId=' + item.supportId).success(function(result) {
            $scope.worklogViewRows = (result && result.supportBean && result.supportBean.worklogRows) ? result.supportBean.worklogRows : [];
        });
    };

    $scope.closeWorklogView = function() {
        $scope.showWorklogView = false;
    };

    $scope.worklogViewTotalDays = function() {
        var t = 0;
        angular.forEach($scope.worklogViewRows, function(r) { t += (parseInt(r.workDays, 10) || 0); });
        return t;
    };

    $scope.worklogViewTotalHours = function() {
        var t = 0;
        angular.forEach($scope.worklogViewRows, function(r) { t += (parseFloat(r.workHours) || 0); });
        return Math.round(t * 100) / 100;
    };
    $scope.statusList=[
    	 {id: 'Open', text: 'Open'},
         {id: 'Approved', text: 'Approved'},
        {id: 'Preliminary Analysis', text: 'Preliminary Analysis'},
        {id: 'Work InProgress', text: 'Work InProgress'},
        {id: 'Deployed', text: 'Deployed'},
        {id: 'Waiting for User Confirmation', text: 'Waiting for User Confirmation'},
        {id: 'Waiting for Approval', text: 'Waiting for Approval'},
        {id: 'Waiting for Clarification', text: 'Waiting for Clarification'},
        {id: 'ReOpened', text: 'ReOpened'},
        {id: 'Closed', text: 'Closed'},
        {id: 'Auto Closed', text: 'Auto Closed'}
      ];
      
       $scope.adminStatusList=[
    	 {id: 'Open', text: 'Open'},
         {id: 'Approved', text: 'Approved'},
        {id: 'Preliminary Analysis', text: 'Preliminary Analysis'},
        {id: 'Work InProgress', text: 'Work InProgress'},
        {id: 'Deployed', text: 'Deployed'},
        {id: 'Waiting for User Confirmation', text: 'Waiting for User Confirmation'},
        {id: 'Waiting for Approval', text: 'Waiting for Approval'},
        {id: 'Waiting for Clarification', text: 'Waiting for Clarification'},
        {id: 'ReOpened', text: 'ReOpened'},
        {id: 'Closed', text: 'Closed'},
        {id: 'Auto Closed', text: 'Auto Closed'},
        {id: 'Not Closed', text: 'Not Closed'}
      ];
  
    
    $scope.userId=$('#userId').val();
	 console.log("userId111111",$scope.userId);

 // Compute KPI card counts instantly from the loaded rowCollection
 // so the cards reflect numbers immediately without waiting for 6
 // separate count endpoints to return.
 $scope.computeCardCounts = function() {
     try {
         var rows = $scope.rowCollection || [];
         var assignedStatuses = ['Open', 'ReOpened', 'Work InProgress'];
         var supportStatuses  = ['Open', 'Approved', 'Preliminary Analysis', 'Work InProgress', 'Deployed', 'ReOpened', 'OnHold'];
         var userStatuses     = ['Waiting for User Confirmation', 'Waiting for Clarification'];
         var c = { assigned: 0, open: 0, closed: 0, pendS: 0, pendU: 0 };
         for (var i = 0; i < rows.length; i++) {
             var s = rows[i] && rows[i].status;
             if (!s) continue;
             if (assignedStatuses.indexOf(s) !== -1) c.assigned++;
             if (s === 'Open')                       c.open++;
             if (s === 'Closed' || s === 'Auto Closed') c.closed++;
             if (supportStatuses.indexOf(s) !== -1)  c.pendS++;
             if (userStatuses.indexOf(s) !== -1)     c.pendU++;
         }
         $scope.assignedListCount       = c.assigned;
         $scope.agendaListCount         = c.open;
         $scope.closedListCount         = c.closed;
         $scope.pendingListCount        = c.pendS;
         $scope.pendingWithUserListCount= c.pendU;
         $scope.completedListCount      = rows.length;
     } catch (e) {
         console && console.warn && console.warn('[ITSupport] computeCardCounts failed', e);
     }
     // Chart is best-effort; never let it block the digest cycle.
     try { if (typeof $scope.getchartData === 'function') $scope.getchartData(); }
     catch (e) { console && console.warn && console.warn('[ITSupport] chart failed', e); }
 };

 // ----- Session cache -----
 // We persist the last successful rowCollection in sessionStorage. When the
 // page reloads (or the user comes back from view/edit), cards & table render
 // INSTANTLY from cache, then the API refresh runs in the background to keep
 // the data current. Cache is per-user-session so it's safe.
 var ITS_CACHE_KEY = 'its_rowCache_v1';
 var ITS_CACHE_TTL = 5 * 60 * 1000; // 5 minutes

 function _itsReadCache() {
     try {
         var raw = window.sessionStorage && sessionStorage.getItem(ITS_CACHE_KEY);
         if (!raw) return null;
         var obj = JSON.parse(raw);
         if (!obj || !obj.t || (Date.now() - obj.t) > ITS_CACHE_TTL) return null;
         if (obj.uid !== $scope.userId) return null;
         return Array.isArray(obj.rows) ? obj.rows : null;
     } catch (e) { return null; }
 }
 function _itsWriteCache(rows) {
     try {
         if (!window.sessionStorage) return;
         sessionStorage.setItem(ITS_CACHE_KEY, JSON.stringify({
             t: Date.now(), uid: $scope.userId, rows: rows || []
         }));
     } catch (e) { /* quota or disabled — ignore */ }
 }

 // Paint cards immediately from cache (if present) before any HTTP call returns.
 (function _instantPaintFromCache() {
     var cached = _itsReadCache();
     if (cached && cached.length) {
         $scope.rowCollection = cached;
         $scope.computeCardCounts();
     }
 })();

 $scope.getSupportList = function() {
	//Allowed Farshin to view Admin record similar to Support team
     if($scope.userId == 'M001' || $scope.userId == 'E046' || $scope.userId == 'E1385' || $scope.userId == 'M022'){
         $http.get("api/ITSupport/getSupportList").success(function(response) {
              $scope.rowCollection = response.supportList;
              $scope.computeCardCounts();
              _itsWriteCache($scope.rowCollection);
            });
    }else{
         $http.get("api/ITSupport/getSupportListBasedUser").success(function(response) {
            $scope.rowCollection =  response.supportListBasedOnUser;
            $scope.computeCardCounts();
            _itsWriteCache($scope.rowCollection);
           });
     }
    }

	$scope.search = function() {
		if (!$scope.itSupport.fromDate && $scope.itSupport.toDate) {
			logger.logError("Please Choose From Date");
		}
		else if ($scope.itSupport.fromDate && !$scope.itSupport.toDate) {
			logger.logError("Please Choose To Date");
		} else {
			//Allowed Farshin to view Admin record similar to Support team
			if ($scope.userId == 'M001' || $scope.userId == 'M022' || $scope.userId == 'M003') {
				$http.post("api/ITSupport/getSearchList", $scope.itSupport).success(function(response) {
					if (response.supportList.length > 0) {
						$scope.rowCollection = response.supportList;
					} else {
						logger.logError("No records available!");
						$scope.rowCollection = [];
					}
			          $scope.computeCardCounts();
			          _itsWriteCache($scope.rowCollection);
				});
			} else {
				$http.post("api/ITSupport/getSearchListBasedUser", $scope.itSupport).success(function(response) {
					if (response.supportList.length > 0) {
						$scope.rowCollection = response.supportList;
					} else {
						logger.logError("No records available!");
						$scope.rowCollection = [];
					}
			          $scope.computeCardCounts();
			          _itsWriteCache($scope.rowCollection);
				});
			}
		}
	}
	// Always load the list synchronously on init — the simplest, safest path.
	// Filter restore happens on a $timeout below so it can't break the
	// initial controller construction or the template's $compile pass.
	$scope.getSupportList();
	$timeout(function() {
		try {
			var s = $rootScope.itSupportSavedState;
			if (!s) return;
			if (s.filter) angular.extend($scope.itSupport, s.filter);
			if (s.activeFilter) {
				var card = s.activeFilter;
				if (['Assigned','PendingSupport','PendingUser','Total','Open','Closed'].indexOf(card) !== -1) {
					$scope.activeFilter = '';
					$scope.filterByDashboard(card);
				} else if (s.filter) {
					$scope.search();
				}
			} else if (s.filter && (s.filter.fromDate || s.filter.toDate || s.filter.status || s.filter.raisedBy)) {
				$scope.search();
			}
		} catch (e) {
			console && console.warn && console.warn('[ITSupport] restore failed', e);
		} finally {
			$rootScope.itSupportSavedState = null;
		}
	}, 50);

	$scope.getRaisedByList = function() {
		$http.get("api/ITSupport/getRaisedByList").success(function(response) {
			// strip rows where the join produced no employee name (e.g. system tickets)
			$scope.raisedByList = (response.raisedByList || []).filter(function(r) {
				if (!r) return false;
				var id = r.id, text = r.text;
				if (id == null || text == null) return false;
				if (String(id).toLowerCase() === 'null') return false;
				if (String(text).toLowerCase() === 'null') return false;
				if (String(text).trim() === '') return false;
				return true;
			});
		});
	}
	$scope.getRaisedByList();

	$scope.getAssignedToList = function() {
		$http.get("api/ITSupport/getAssignedToList").success(function(response) {
			$scope.assignedToList = response.assignedToList;
			console.log("AssignedToList", $scope.assignedToList);
		});
	}
	$scope.getAssignedToList();
       
       $scope.getModulesList = function() {
    	   var flag = false;
    	   if( $location.search().supportId != null &&
    			   $location.search().supportId != "" &&
    			   $location.search().supportId != undefined){
    		   flag= true;
    	   }

           $http.get("api/ITSupport/getModulesList?edit="+flag).success(function(response) {
          	 console.log("ModulesList",response);
            $scope.moduleList = response.modulesList;
           });
       
       }
       $scope.getModulesList();

  //  $scope.tenantId = $('#tenantId').val();
/*    $scope.userId = $('#userName').val();
    $scope.isMaster = $('#isMaster').val();
    $scope.empId = $('#empId').val();
   //console.log("tenantId",  $scope.tenantId );
    console.log("userId",  $scope.userId);
    console.log("isMaster",$scope.isMaster);
    console.log("empId",$scope.empId);*/
    
       $scope.filename = "";
       $scope.filePath = "";
	    //Excel Export	
		 $scope.exportExcel11 = function(){

			if ($scope.userId == 'M001' || $scope.userId == 'E046' || $scope.userId == 'E1385' || $scope.userId == 'M022') {
		            $http.post('api/ITSupport/ExportExcel', $scope.itSupport).success(function(response) {
		                if(response){
//		                    debugger;
		                    $scope.filename = response.fileName;
		                    $scope.filePath = "filePath/" + response.fileName;
//		                    $("#Export").bind('click', function() {
//		                    });
//		                    $('#Export').simulateClick('click');
//							$timeout(function() { $('#Export').simulateClick('click') });

							$('#exportXlIT').remove();
							$('.excel').append('<div id="exportXlIT"></div>');
							var file = '<a id="tbExportIT" stype="display:none" href="'+ $scope.filePath + '" download="' + $scope.filename + '"></a>'
							$('#exportXlIT').append(file);
							$("#tbExportIT").bind('click', function() {
								//  alert('clicked');
							});
							$('#tbExportIT').simulateClick('click');

		                    logger.logSuccess("Exported successfully!");
		                    
		                }else{
		                    logger.logError("Failed to export");
		                }
		                
		            }).error(function(response) {
		                logger.logError("Error Please Try Again");
		            });
				} else {
		            $http.post('api/ITSupport/ExportExcelBasedUser', $scope.itSupport).success(function(response) {
		                if(response){
//		                    debugger;
		                    $scope.filename = response.fileName;
		                    $scope.filePath = "filePath/" + response.fileName;
//		                    $("#Export").bind('click', function() {
//		                    });
//		                    $('#Export').simulateClick('click');
//							$timeout(function() { $('#Export').simulateClick('click') });

							$('#exportXlIT').remove();
							$('.excel').append('<div id="exportXlIT"></div>');
							var file = '<a id="tbExportIT" stype="display:none" href="' + $scope.filePath + '" download="' + $scope.filename + '"></a>'
							$('#exportXlIT').append(file);
							$("#tbExportIT").bind('click', function() {
								//  alert('clicked');
							});
							$('#tbExportIT').simulateClick('click');

		                    logger.logSuccess("Exported successfully!");
		                }else{
		                    logger.logError("Failed to export");
		                }
		                
		            }).error(function(response) {
		                logger.logError("Error Please Try Again");
		            });
				}
		    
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
		  
    
    $scope.add = function(){
    	 $state.go('app.master.user.itsupportAdd');
    	 
//    	 $http.get("api/ITSupport/WaitUserConfirmCountList").success(function(response) {
//         	 console.log("WaitUserConfirmCountList",response);
//            $scope.addcount = response.waitUserConfirmCount;
//            console.log("addcount",$scope.addcount);
//          });
    	 
    }
    
    
    
    
    // Save the current filter state before navigating away so it survives
    // the round-trip back to the list page.
    $scope._saveListState = function() {
        $rootScope.itSupportSavedState = {
            filter: angular.copy($scope.itSupport),
            activeFilter: $scope.activeFilter || ''
        };
    };

    $scope.view = function(supportId) {
        $scope._saveListState();
        // Use $state.go for SPA-style next-page navigation (consistent with $scope.add).
        $state.go('app.master.user.itsupportView', { supportId: supportId });
    };

    // Used by the TKT NO <a href> in the table so the browser opens the view
    // page in a new tab (target="_blank") with a real URL.
    $scope.viewHref = function(supportId) {
        try {
            return $state.href('app.master.user.itsupportView', { supportId: supportId });
        } catch (e) {
            // Fallback to a plain hashbang URL if the state isn't ready yet.
            return '#/user/itsupport/view?supportId=' + supportId;
        }
    };

    $scope.editRow = function(supportId) {
        $scope._saveListState();
        $state.go('app.master.user.itsupportEdit', { supportId: supportId });
    };
    
			$scope.deleteRow = function(supportId) {
			    	console.log("supportId",supportId);
			        ngDialog.openConfirm().then(function() {
			            var url ='api/ITSupport/delete?supportId=' + supportId;
			             $http.get(url).success(function(data) {
			                if (data == true) {                    
			                    logger.logSuccess("Deleted Successfully");
			                    $state.go("app.master.user.itsupport"); 
                                //$state.reload();  
                                $scope.getSupportList();
			                } else {
			                    logger.logError("Error in Delete");
			                }
			            }).error(function(data) {
			                logger.logError("Error in deleting Record!");
			            });
			        });
			
			    };
			    
			    
			    //completed Count
			    
				
				    $scope.DiscriptionDetails = function(supportId) {
				        ngDialog.close();
				        ngDialog.open({
				            template : 'description',
				            scope : $scope
				        });
				        $http.get('api/ITSupport/discription?supportId='+supportId).success(function(response) {
				            $scope.popupDescription = response.supportBean.description;
				        });
				    }

				    // Show full remarks in a popup (instead of stuffing the cell with text).
				    $scope.showRemarks = function(supportItem) {
				        ngDialog.close();
				        $scope.popupRemarks = (supportItem && supportItem.remarks) || '';
				        $scope.popupRemarksTicket = (supportItem && supportItem.ticketNumber) || '';
				        ngDialog.open({
				            template : 'remarks',
				            scope : $scope
				        });
				    };

				    $scope.closeDialog = function() {
				        ngDialog.close();
				    };
				    
			    
			    
			    // Card counts are computed client-side from rowCollection in
			    // computeCardCounts() so the dashboard reflects numbers
			    // instantly. The individual count endpoints below are kept
			    // as no-op stubs so any external caller (e.g. resetData) works.
			    $scope.getAssignedList  = function() { $scope.computeCardCounts(); };
			    $scope.getAgendaList    = function() { $scope.computeCardCounts(); };
			    $scope.getClosedList    = function() { $scope.computeCardCounts(); };
			    $scope.getCompletedList = function() { $scope.computeCardCounts(); };
			    $scope.getPendingList   = function() { $scope.computeCardCounts(); };
			    
			    //Donut Chart
			    
			   
				/*   new Chart(document.getElementById("doughnut-chart"), {
				        type: 'doughnut',
				        data: {
				          labels: ["Africa", "Asia", "Europe", "Latin America", "North America"],
				          datasets: [
				            {
				              label: "Population (millions)",
				              backgroundColor: ["#3e95cd", "#8e5ea2","#3cba9f","#e8c3b9","#c45850"],
				              data: [2478,5267,734,784,433]
				            }
				          ]
				        },
				        options: {
				          title: {
				            display: true,
				            text: 'Predicted world population (millions) in 2050'
				          }
				        }
				    });*/
			  
			    
			    
			    $scope.getchartData = function(){
				if (typeof Highcharts === 'undefined') return;
				if (!document.getElementById('container')) return;
				var _closed = Math.max(0, ($scope.completedListCount || 0) - ($scope.pendingListCount || 0) - ($scope.pendingWithUserListCount || 0));
				var _pendS  = $scope.pendingListCount || 0;
				var _pendU  = $scope.pendingWithUserListCount || 0;
				var _total  = _closed + _pendS + _pendU;
				$scope.chartTotal     = _total;
				$scope.chartClosedPct = _total ? Math.round(_closed * 100 / _total) : 0;
				$scope.chartPendSPct  = _total ? Math.round(_pendS  * 100 / _total) : 0;
				$scope.chartPendUPct  = _total ? Math.round(_pendU  * 100 / _total) : 0;
				$scope.chartClosed    = _closed;
				$scope.chartPendS     = _pendS;
				$scope.chartPendU     = _pendU;

				// Each ring shows ONE metric as a filled arc against a translucent track.
				// Three concentric rings = "Activity Rings" style — unique and modern.
				var trackColor = 'rgba(255,255,255,0.10)';
				var ring = function(filledColorTop, filledColorBot, value, total) {
					value = total ? Math.max(0, value) : 0;
					var rest = Math.max(0, (total || 0) - value);
					return [
						{
							y: value,
							color: {
								linearGradient: { x1: 0, y1: 0, x2: 1, y2: 1 },
								stops: [[0, filledColorTop], [1, filledColorBot]]
							}
						},
						{ y: rest, color: trackColor, borderColor: 'transparent' }
					];
				};

				Highcharts.chart('container', {
					chart: {
						type: 'pie',
						backgroundColor: 'transparent',
						plotBorderWidth: 0, plotShadow: false,
						height: 150, spacing: [2,2,2,2],
						style: { fontFamily: 'Segoe UI, Roboto, Arial, sans-serif' }
					},
					credits: { enabled: false },
					exporting: { enabled: false },
					title: {
						text: '<div style="text-align:center;line-height:1;">' +
								'<div style="font-size:22px;font-weight:800;color:#fff;letter-spacing:-0.5px;">' + _total + '</div>' +
								'<div style="font-size:8px;font-weight:800;color:rgba(255,255,255,0.65);letter-spacing:1.4px;margin-top:2px;">TOTAL</div>' +
							  '</div>',
						align: 'center', verticalAlign: 'middle', useHTML: true,
						y: 2
					},
					tooltip: {
						useHTML: true,
						backgroundColor: 'rgba(255,255,255,0.96)',
						borderColor: 'transparent', borderRadius: 8, shadow: true,
						style: { color: '#1e2a4a', fontSize: '12px', fontWeight: '700' },
						formatter: function() {
							if (this.point.color === trackColor) return false;
							var pct = _total ? Math.round(this.y * 100 / _total) : 0;
							return '<b>' + this.series.name + '</b><br>' + this.y + ' tickets (' + pct + '%)';
						}
					},
					plotOptions: {
						pie: {
							borderWidth: 0,
							allowPointSelect: false,
							cursor: 'default',
							dataLabels: { enabled: false },
							states: {
								hover: { brightness: 0.08, halo: { size: 6, opacity: 0.18 } },
								inactive: { opacity: 1 }
							},
							animation: { duration: 1100 },
							startAngle: 0
						}
					},
					series: [
						{
							name: 'Closed',
							size: '100%', innerSize: '78%',
							data: ring('#7dffb6', '#0ba360', _closed, _total),
							enableMouseTracking: true
						},
						{
							name: 'Pending with Support',
							size: '76%', innerSize: '54%',
							data: ring('#ffb199', '#eb3349', _pendS, _total),
							enableMouseTracking: true
						},
						{
							name: 'Pending with Users',
							size: '52%', innerSize: '30%',
							data: ring('#ffe29a', '#f08c00', _pendU, _total),
							enableMouseTracking: true
						}
					],
					navigation: { buttonOptions: { enabled: false } }
				});
				return;
			};
			$scope.__legacyChart =function(){
	                console.log("$scope.completedListCount",$scope.completedListCount);
	                console.log("$scope.completedListCount",$scope.pendingListCount);
			$scope.totalClosedTickets = Math.abs($scope.completedListCount - $scope.pendingListCount - $scope.pendingWithUserListCount);
	                Highcharts.setOptions({
	                    colors: ['#50B432', '#dc2d0a', '#0a2ddc']
	                    /*colors: Highcharts.map(Highcharts.getOptions().colors, function (color) {
	                        return {
	                            radialGradient: {
	                                cx: 0.5,
	                                cy: 0.3,
	                                r: 0.7
	                            },
	                            stops: [
	                                [0, color],
	                                [1, Highcharts.color(color).brighten(-0.3).get('rgb')] // darken
	                            ]
	                        };
	                    })*/
	                });

	                // Build the chart
	                Highcharts.chart('container', {
	                    chart: {
	                        plotBackgroundColor: null,
	                        plotBorderWidth: null,
	                        plotShadow: false,
	                        type: 'pie',
	                        height: (12 / 12 * 125)
	                    },
	                    credits: {
	                        enabled: false
	                      },
	                    title: {
	                        text: ''
	                    },
	                    tooltip: { enabled: true },
	                    accessibility: {
	                        point: {
	                            valueSuffix: ''
	                        }
	                    },
	                    plotOptions: {
	                        pie: {
	                            allowPointSelect: false,
	                            cursor: 'pointer',
	                            size: '100',
	                            dataLabels: {
	                                enabled: false
	                            }
	                        },
	                        series: {
	                            states: {
	                                inactive: {
	                                    opacity: 1,
	                                },
	                            },
	                        }
	                    },
	                    series: [{
	                        name: 'Count',
	                        data: [
	                            { name: 'Closed', y: $scope.totalClosedTickets },
	                            { name: 'Pending with Support', y: $scope.pendingListCount },
	                            { name: 'Pending with User', y: $scope.pendingWithUserListCount }
	                          
	                        ]
	                    }],
	                    navigation: {
	                        buttonOptions: {
	                            enabled: false
	                        }
	                    }
	                });
			    }
			    
			    

	$scope.resetData = function() {
		$scope.itSupport = {
			raisedBy: '',
			status: '',
			fromDate: '',
			toDate: '',
			assignedTo: '',
			issueType: ''
		}
		$scope.activeFilter = '';
		$rootScope.itSupportSavedState = null;
		$scope.getSupportList();   // reload — computeCardCounts runs inside
	};
	
	//////////SUPPORT AND USERS TICKETS PENDING BUTTON START///////////////

	$scope.activeFilter = '';

	$scope.filterByDashboard = function(type) {
	    $scope.itSupport.fromDate = '';
	    $scope.itSupport.toDate = '';
	    $scope.itSupport.raisedBy = '';
	    $scope.itSupport.issueType = '';
	    $scope.itSupport.assignedTo = '';

	    // toggle off if the same card is clicked twice -> reset to full list
	    if ($scope.activeFilter === type) {
	        $scope.activeFilter = '';
	        $scope.itSupport.status = '';
	        $scope.getSupportList();
	        return;
	    }
	    $scope.activeFilter = type;

	    var searchUrl = ($scope.userId == 'M001' || $scope.userId == 'M022' || $scope.userId == 'M003') ?
	                    "api/ITSupport/getSearchList" : "api/ITSupport/getSearchListBasedUser";

	    if (type === 'Total') {
	        $scope.itSupport.status = '';
	        $scope.getSupportList();
	    }
	    else if (type === 'Open') {
	        $scope.itSupport.status = 'Open';
	        $scope.search();
	    } 
	    else if (type === 'Closed') {
	        $scope.itSupport.status = 'Closed';
	        $scope.search();
	    }
	    else if (type === 'Assigned') {
	        $scope.itSupport.status = ''; 
	        $http.post(searchUrl, $scope.itSupport).success(function(response) {
	            var allData = response.supportList || [];
	            var assignedStatuses = ['Open', 'ReOpened', 'Work InProgress'];
	            
	            $scope.rowCollection = allData.filter(function(item) {
	                return assignedStatuses.indexOf(item.status) !== -1;
	            });
	            
	            if ($scope.rowCollection.length === 0) {
	                logger.logError("No Assigned records available!");
	            }
	        });
	    }
	    else if (type === 'PendingSupport') {
	        $scope.itSupport.status = ''; 
	        $http.post(searchUrl, $scope.itSupport).success(function(response) {
	            var allData = response.supportList || [];
	            var supportStatuses = ['Open', 'Approved', 'Preliminary Analysis', 'Work InProgress', 'Deployed', 'ReOpened', 'OnHold'];
	            
	            $scope.rowCollection = allData.filter(function(item) {
	                return supportStatuses.indexOf(item.status) !== -1;
	            });
	            
	            if ($scope.rowCollection.length === 0) {
	                logger.logError("No Pending Support records available!");
	            }
	        });
	    }
	    else if (type === 'PendingUser') {
	        $scope.itSupport.status = ''; 
	        $http.post(searchUrl, $scope.itSupport).success(function(response) {
	            var allData = response.supportList || [];
	            var userStatuses = ['Waiting for User Confirmation', 'Waiting for Clarification'];
	            
	            $scope.rowCollection = allData.filter(function(item) {
	                return userStatuses.indexOf(item.status) !== -1;
	            });
	            
	            if ($scope.rowCollection.length === 0) {
	                logger.logError("No Pending User records available!");
	            }
	        });
	    }

	    $timeout(function() {
	        if ($("#dt_basic").length) {
	            $('html, body').animate({
	                scrollTop: $("#dt_basic").offset().top - 100
	            }, 500);
	        }
	    }, 400);
	};
	
	//////////SUPPORT AND USERS TICKETS PENDING BUTTON END///////////////

	

});


app.controller('itsupportaddctrl', function($scope, $rootScope, $http,$location, logger, utilsService, ngDialog, $state, sharedProperties,$window, $stateParams,validationService,$filter,$timeout,toaster) {
        console.log('[ITSupport] add/edit/view controller loaded — build 20260504i');

        // Read hidden inputs defensively — the view page doesn't render them,
        // so getElementById can return null. Falling back to '' prevents the
        // entire controller from throwing during construction (which would
        // leave {{...}} bindings unevaluated).
        var _uidEl  = document.getElementById('userId');
        var _unEl   = document.getElementById('userName');
        $scope.userId   = _uidEl ? _uidEl.value : '';
        $scope.userName = _unEl  ? _unEl.value  : '';
        //alert(userId);
        console.log("userId",$scope.userId);

        $scope.showAssignedSupport= false;
        
	$scope.edit = false;
	// Only M001 gets the "Raised By" employee picker on the add page, so only
	// M001 may start with an empty raisedBy. Every other login sees a read-only
	// label and must be pre-filled, otherwise raised_by is saved blank.
	if ($scope.userId == 'M001') {
	$scope.itSupport={
		requestDate:'',
		issueType:'',
		modeofReq:'',
		subject:'',
		description:'',
		assignedTo:'',
		raisedBy: '',
		raisedByUser:'',
		raisedByUserName:'',
		status:'',
		remarks:'',
		supportId:0,
		supportTeamId:'',
		ticketNumber:'',
		issueFlag:'NORMAL',
		timelineDateComplete:'',
		module:'',
		moduleHead:'',
		regionalHead:'',
		moduleHeadMailId:'',
		csaLogo:'',
        assignedToName:'',
        fixreason:'',
        firstStatusDate:'',
        secondStatusDate:'',
        thirdStatusDate:'',
        assignedToSupportTeam:'',
        addCCEmails : ''
			
	}
	} else {
	$scope.itSupport={
		requestDate:'',
		issueType:'',
		modeofReq:'',
		subject:'',
		description:'',
		assignedTo:'',
		raisedBy:$scope.userId,
		raisedByUser:'',
		raisedByUserName:'',
		status:'',
		remarks:'',
		supportId:0,
		supportTeamId:'',
		ticketNumber:'',
		issueFlag:'NORMAL',
		timelineDateComplete:'',
		module:'',
		moduleHead:'',
		regionalHead:'',
		moduleHeadMailId:'',
		csaLogo:'',
        assignedToName:'',
        fixreason:'',
        firstStatusDate:'',
        secondStatusDate:'',
        thirdStatusDate:'',
        assignedToSupportTeam:'',
        addCCEmails : ''
			
	}
	}
	
	$scope.itSupport.status='Open';
	
	$scope.moduleHeadMailId="";
	console.log("itSupport save datas",$scope.itSupport);
	$scope.ExistingRemark="";
	   var editid = $location.search().supportId;   
	console.log("editid",editid);
	$scope.timeTakenMandatoryStatuses = ['Deployed','Waiting for User Confirmation','Accepted','Closed','Auto Closed'];
    $scope.validateTimeTakenMandatory = function() {
        if (($scope.userId == 'M001') && $scope.timeTakenMandatoryStatuses.indexOf($scope.itSupport.status) !== -1) {
            var d = parseFloat($scope.itSupport.timeTakenDays) || 0;
            var h = parseFloat($scope.itSupport.timeTakenHours) || 0;
            if (d <= 0 && h <= 0) {
                logger.logError("Time Taken is mandatory when the status is " + $scope.itSupport.status + ". Please add the Time Sheet before saving.");
                return false;
            }
        }
        return true;
    };

    $scope.showWorklogModal = false;
    if (!$scope.itSupport.worklogRows) { $scope.itSupport.worklogRows = []; }

    $scope.worklogToday = function() {
        var d = new Date();
        var dd = ('0' + d.getDate()).slice(-2);
        var mm = ('0' + (d.getMonth() + 1)).slice(-2);
        return dd + '/' + mm + '/' + d.getFullYear();
    };

    $scope.addWorklogRow = function() {
        if (!$scope.itSupport.worklogRows) { $scope.itSupport.worklogRows = []; }
        $scope.itSupport.worklogRows.push({
            srNo: $scope.itSupport.worklogRows.length + 1,
            workDate: $scope.worklogToday(),
            developer: $scope.itSupport.assignedToSupportTeam,
            taskDescription: '',
            workDays: 0,
            workHours: 0
        });
    };

    $scope.removeWorklogRow = function(index) {
        $scope.itSupport.worklogRows.splice(index, 1);
        angular.forEach($scope.itSupport.worklogRows, function(r, i) { r.srNo = i + 1; });
    };

    $scope.openWorklogModal = function() {
        if (!$scope.itSupport.worklogRows) { $scope.itSupport.worklogRows = []; }
        if ($scope.itSupport.worklogRows.length === 0) { $scope.addWorklogRow(); }
        $scope.showWorklogModal = true;
    };

    $scope.worklogTotalDays = function() {
        var t = 0;
        angular.forEach($scope.itSupport.worklogRows, function(r) { t += (parseInt(r.workDays, 10) || 0); });
        return t;
    };

    $scope.worklogTotalHours = function() {
        var t = 0;
        angular.forEach($scope.itSupport.worklogRows, function(r) { t += (parseFloat(r.workHours) || 0); });
        return Math.round(t * 100) / 100;
    };

    $scope.saveWorklog = function() {
        $scope.itSupport.timeTakenDays = $scope.worklogTotalDays();
        $scope.itSupport.timeTakenHours = $scope.worklogTotalHours();
        $scope.showWorklogModal = false;
    };

    $scope.closeWorklogModal = function() {
        $scope.showWorklogModal = false;
    };
	
	$scope.teamListNM = [];
    $scope.teamList = [];
    $scope.employeeMasterList = [];
    $scope.supportTeamUserList = [];
	$scope.issueTypeDetailsList = [];

 
	 var currentTime = new Date();
     var hr = currentTime.getHours();
     hr = ("0" + hr).slice(-2);
     var min = currentTime.getMinutes();
     min = ("0" + min).slice(-2);

     var d = new Date();
     var year = d.getFullYear();
     var month = d.getMonth() + 1;
     if (month < 10) {
         month = "0" + month;
     }
     ;
     var day = d.getDate();
     var todaydate = day + "/" + month + "/" + year;
     
     $scope.itSupport.requestDate=todaydate;
     //$scope.itSupport.raisedBy='Paragon';
    
     
     
    //$scope.userId = $('#userName').val();
         $scope.isMaster = $('#isMaster').val();
         $scope.empId = $('#userId').val();
        console.log("tenantId",  $scope.tenantId );
        // console.log("userId",  $scope.userId);
         console.log("isMaster",$scope.isMaster);
         console.log("empId",$scope.empId);
     
         $scope.allIssueTypeList = [
    	     { id: 'Report an Issue', text: 'Report an Issue' },
    	    { id: 'Access Request', text: 'Access Request' },
    	    { id: 'Change Request', text: 'Change Request' },
    	    { id: 'General Queries', text: 'General Queries' }, 
    	    { id: 'Amendment', text: 'Amendment' },
    	    { id: 'Clarification/Details', text: 'Clarification/Details' },
    	    { id: 'Technical Issue', text: 'Technical Issue' },
     	    { id: 'New Feature', text: 'New Feature' },
    	    { id: 'New Report', text: 'New Report' },
    	    { id: 'New User Creation', text: 'New User Creation' },
    	    { id: 'User Deactivation', text: 'User Deactivation' },
    	    { id: 'Modify users access rights', text: 'Modify users access rights' }
    	];

      if ($scope.empId === "M001" || $scope.empId === "M022") {
    	    // Admin sees all
    	    $scope.issueTypeList = angular.copy($scope.allIssueTypeList);
    	} else {
    	    // Normal user sees only first 4
    	    $scope.issueTypeList = $scope.allIssueTypeList.slice(0, 4);
    	} 
		
		$scope.ticketTypeList = [
		    { id: 'Mail', text: 'Mail' },
		    { id: 'Chat', text: 'Chat' },
		    { id: 'Teams', text: 'Teams' },
		    { id: 'Ticket', text: 'Ticket' }
		];
		
		// Non-editable status options
		$scope.statusListNonEditable = [
		    { id: 'Open', text: 'Open' },
		    { id: 'Waiting for Approval', text: 'Waiting for Approval' },
		    { id: 'OnHold', text: 'OnHold' }
		];
		
		// Editable status options (without status enable)
		$scope.statusListEditable = [
		    { id: 'Open', text: 'Open' },
		    { id: 'ReOpened', text: 'ReOpened' },
		    { id: 'Closed', text: 'Closed' },
		    { id: 'Approve', text: 'Approve' },
		    { id: 'Approved', text: 'Approved' },
		    { id: 'Waiting for Approval', text: 'Waiting for Approval' },
		    { id: 'Waiting for User Confirmation', text: 'Waiting for User Confirmation' },
		    { id: 'Auto Closed', text: 'Auto Closed' }
		];
		
		// Editable status options (with status enable and agent checks)
		$scope.statusListAgent = [
		    { id: 'Open', text: 'Open', disabled: $scope.isAgent },
		    { id: 'Approved', text: 'Approved' },
		    { id: 'Preliminary Analysis', text: 'Preliminary Analysis', disabled: $scope.isAgent },
		    { id: 'Work InProgress', text: 'Work InProgress', disabled: $scope.isAgent },
		    { id: 'Deployed', text: 'Deployed', disabled: $scope.isAgent },
		    { id: 'Waiting for User Confirmation', text: 'Waiting for User Confirmation', disabled: $scope.isAgent },
		    { id: 'ReOpened', text: 'ReOpened' },
		    { id: 'Closed', text: 'Closed' },
		    { id: 'OnHold', text: 'OnHold' },
		    { id: 'Rejected as Not Feasible', text: 'Rejected as Not Feasible' },
		    { id: 'Waiting for Approval', text: 'Waiting for Approval' },
		    { id: 'Waiting for Clarification', text: 'Waiting for Clarification' },
		    { id: 'Auto Closed', text: 'Auto Closed' }
		];


//$scope.itSupport.issueType = $scope.issueTypeList 

		$scope.additionalCCMailList = [];
	     $http.get('api/ITSupport/getAdditionalCCMailList').success(function(datas) {
				$scope.additionalCCMailList = datas.additionalCCMailList;
			}).error(function(data) {
			});

         
         if( $scope.empId == 'M001' || $scope.empId == 'E046' || $scope.empId == 'M022'){
            $scope.showAssignedSupport =true;
         }
         
         $scope.getEmployeeMasterList = function() {
             $http.get("api/ITSupport/getEmployeeMasterList").success(function(response) {
                 $scope.employeeMasterList = response.employeeMasterList || [];
                 // Recompute the friendly label now that the list is loaded.
                 if ($scope.itSupport && $scope.itSupport.raisedBy) {
                     $scope.itSupport.raisedByDisplay = $scope.formatEmployee($scope.itSupport.raisedBy);
                 }
             });
         }
        $scope.getEmployeeMasterList();

        // Resolve an employee ID into a friendly "M022 - KAUSALYA - email" label
        // using the already-loaded employeeMasterList. Falls back to the raw id
        // when the list isn't loaded yet or no match exists, so the UI never
        // ends up empty.
        $scope.formatEmployee = function(empId) {
            if (!empId) return '';
            // Strip any " - X" suffix that might already be on the value
            var idOnly = String(empId).split(' - ')[0].trim();
            if (!$scope.employeeMasterList || !$scope.employeeMasterList.length) return empId;
            for (var i = 0; i < $scope.employeeMasterList.length; i++) {
                var e = $scope.employeeMasterList[i];
                if (e && String(e.id).trim() === idOnly) {
                    if (e.text && e.text.indexOf(idOnly) === 0) return e.text;
                    return idOnly + (e.text ? ' - ' + e.text : '');
                }
            }
            return empId;
        };

        // Bulletproof: watch both the employee list AND the raisedBy id, and
        // recompute raisedByDisplay whenever either changes. Catches every
        // ordering of async API responses.
        $scope.$watchGroup([
            function() { return $scope.employeeMasterList && $scope.employeeMasterList.length; },
            function() { return $scope.itSupport && $scope.itSupport.raisedBy; }
        ], function() {
            if ($scope.itSupport && $scope.itSupport.raisedBy) {
                var resolved = $scope.formatEmployee($scope.itSupport.raisedBy);
                // only overwrite when we have something better than the raw id
                if (resolved && resolved !== $scope.itSupport.raisedBy) {
                    $scope.itSupport.raisedByDisplay = resolved;
                } else if (!$scope.itSupport.raisedByDisplay) {
                    $scope.itSupport.raisedByDisplay = $scope.itSupport.raisedBy;
                }
            }
        });
         
         $scope.getSupportTeamUsersList = function() {
             $http.get("api/ITSupport/getSupportTeamUsersList").success(function(response) {
                 console.log("SupportTeamUsersList",response);
                 $scope.supportTeamUserList = response.supportTeamUserList;
                 $scope.itSupport.assignedToSupportTeam = 1;
             });
         }
        $scope.getSupportTeamUsersList();
        
       //Anbu change normal user select super user 
        $scope.getTeamListNMUser = function() {
            $http.get("api/ITSupport/getSupportTeamListNMUSer").success(function(response) {
             console.log("teamListNM",response);
                $scope.teamListNM = response.teamListNM;
            });
        }
        $scope.getTeamListNMUser();   
        
         
         
     $scope.getTeamList = function() {
         $http.get("api/ITSupport/getSupportTeamList").success(function(response) {
        	 console.log("teamList",response);
             $scope.teamList = response.teamList;
             $scope.itSupport.assignedTo = 5;
         });
     }
     $scope.getTeamList();
     $scope.superUserList = [];
     $scope.superUserFlag = false;
     
     
     
     $scope.superUserList = function() {
         $http.get("api/ITSupport/getsuperUserList?userId="+$scope.empId).success(function(response) {
             $scope.superUserList = response;
         });
     }
     //$scope.superUserList();
     
     $scope.getissueTypeDetails = function() {
         $http.get("api/ITSupport/getissueTypeDetails").success(function(response) {
          console.log("issueTypedetail",response);
             $scope.issueTypeDetailsList = response.issueTypeDetailsList;
         });
     }
     $scope.getissueTypeDetails();

     $http.get("api/ITSupport/getsuperUserListount?userId="+$scope.empId).success(function(response) {
         $scope.superUserFlag = response.superUserFlag;
         if( $scope.empId == "M001" || $scope.empId == "E046" || $scope.empId == "M022"){
             $scope.superUserFlag = true;
         }
     });
 
     
     $scope.getRegionHeadList = function() {
         $http.get("api/ITSupport/getRegionHeadList").success(function(response) {
        	 console.log("RegionHeadList",response);
        	 $scope.regionHeadList = response.regionHeadList;
            
         });
     }
    // $scope.getRegionHeadList();
     
    /* $scope.employeeList = [];
	 $http.post($stateParams.tenantid+'/app/commonUtility/getEmployeeList').success(function(result) {
		  $scope.employeeList = result;
	 });*/
   
     $scope.showIssuePopup = false;
     $scope.popupItems = [];

     $scope.$watch('itSupport.issueType', function (newValue) {

         if (!newValue) {
             $scope.showIssuePopup = false;
             return;
         }

         var matchedItem = $scope.issueTypeDetailsList.find(function (item) {
             return item.issueType === newValue && item.popupEnabled === true;
         });

         if (matchedItem) {
             $scope.popupItems = matchedItem.text.split('/');
             $scope.showIssuePopup = true;
         } else {
             $scope.showIssuePopup = false;
         }

     });

     


     $scope.closePopup = function () {
         $scope.showIssuePopup = false;
     };
     
     $scope.cancel = function() {
         $state.go("app.master.user.itsupport",{tenantid:$stateParams.tenantid});

     };

     // Close the View tab. The view page is opened in a new browser tab via
     // target="_blank" from the list page. This handler tries to close the
     // tab and falls back to navigating back if the browser blocks close().
     $scope.closeViewTab = function() {
         try {
             window.open('', '_self');   // detach so window.close is allowed in some browsers
             window.close();
         } catch (e) { /* fall through */ }
         // Fallback if the browser refused to close (no opener / not script-opened).
         setTimeout(function() {
             if (!window.closed) {
                 if (window.history && window.history.length > 1) {
                     window.history.back();
                 } else {
                     $state.go("app.master.user.itsupport");
                 }
             }
         }, 200);
     };
     
     
     $scope.getModulesList = function() {
  	   var flag = false;
	   if( $location.search().supportId != null &&
			   $location.search().supportId != ""&&
			   $location.search().supportId != undefined){
		   flag= true;
	   }

       $http.get("api/ITSupport/getModulesList?edit="+flag).success(function(response) {
      	 console.log("ModulesList",response);
        $scope.moduleList = response.modulesList;
       });
       
       
   
   }
     $scope.getModulesList();
     
     $scope.getSuperUserbasedonModule = function(){
         if($scope.edit==false) {
        	 if($scope.itSupport.module != undefined && $scope.itSupport.module != "" 
        			 && $scope.itSupport.module != null ){
        		 
        		// 1. Create a copy of the object
                 var dataToSave = angular.copy($scope.itSupport);
                 
                 // 2. Convert CC Emails Array to String for Java
                 if (Array.isArray(dataToSave.addCCEmails)) {
                     dataToSave.addCCEmails = dataToSave.addCCEmails.join(",");
                 }
        		 
             $http.post("api/ITSupport/superUserList",dataToSave).success(function(response) {
                 $scope.itSupport.assignedTo =  parseInt(response.superUser);
             });
        	 }else{
        		  $scope.itSupport.assignedTo = 5 ;
        		  }
         }
         }
     
 	$scope.$watchCollection('itSupport.module', function(newValue, oldValue) {
 		$scope.moduleHeadVal = newValue;
 		if(newValue!=null && newValue!=undefined && newValue != ''){
 		$http.get('api/ITSupport/getModuleHeads?moduleHead='+$scope.moduleHeadVal).success(function(datas) {
  		  console.log("getModuleHeads",datas);
  		  $scope.moduleHeadDet=datas.modulesHeads;
  			 $scope.itSupport.moduleHead=$scope.moduleHeadDet.moduleHeadName;
  		 	  $scope.moduleHeadMailId =$scope.moduleHeadDet.moduleHeadEmail;
  		 	  $scope.getSuperUserbasedonModule($scope.moduleHeadVal);
  	     });
 		}else{
  		  $scope.itSupport.assignedTo = 5;
		  }
		   
 			});
 	
 	

////upload
$scope.upload = false;
$scope.data = {
        files : [] ,
        filesMultiple : []

};

$scope.files = [];
$scope.filesMultiple = [];
 	
 	//Attachment Upload
 	$rootScope.uploadFile = function(element) {
 		 for(var i=0;i<element.files.length;i++){
 	    $scope.excelfile = element.files[i];
 	    
 		 }
 	}


 	$scope.checkundefined = function(value) {
 	    var invalid = false;
 	    if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
 	        invalid = true;
 	    }
 	    return invalid;

 	}
 	$scope.csalogoFiles=[];
 	$scope.csalogoFileName=[];
 	$scope.addImage = function(){
 		  var obj = []

 		     if ($scope.checkundefined($scope.excelfile)) {
 		         logger.logError("Please select the file");
 		     } else {
 		         obj = $filter('filter')($scope.csalogoFiles, {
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
							  $scope.csalogoFiles.push({
								  filename: $scope.excelfile.name,
								  filepath: '',
								  isNew: true

							  });
							  $scope.csalogoFileName.push('filePath/' + $scope.excelfile.name);
							  $scope.excelfile
						  }, 1000);
					  }
				  }
			  });

		  }


	  }


 	$scope.deleteuploadfiles = function(filename) {
 	    $scope.tempfiles = [];
 	    $scope.tempfilename = [];
 	    $scope.csalogoFileName=[];
 	    angular.forEach($scope.files, function(row, index) {
 	        if (filename != row.name) {
 	            $scope.tempfiles.push(row);
 	        }
 	    });
 	    angular.forEach($scope.csalogoFiles, function(row, index) {
 	        if (filename != row.filename) {
 	            $scope.tempfilename.push(row);
 	            $scope.csalogoFileName.push('filePath/'+ row.filename);
 	        }
 	    });
 	   
 	    $scope.files = $scope.tempfiles;
 	    $scope.csalogoFiles = $scope.tempfilename;
 	   $scope.existingFiles=$scope.csalogoFileName;

 	}

 	$scope.downloadNewFile = function(id) {
 	    debugger;
 	    
 	    document.getElementById('tbnewExport'+id).click();

 	}
 	//download
	 $scope.downloadFile=function(){
        $("#tbPdfExport").bind('click', function() {
        });
        $('#tbPdfExport').simulateClick('click');
    }

	$.fn.simulateClick = function() {
		return this.each(function() {
			if ('createEvent' in document) {
				var doc = this.ownerDocument, evt = doc
						.createEvent('MouseEvents');
				evt.initMouseEvent('click', true, true,
						doc.defaultView, 1, 0, 0, 0, 0, false,
						false, false, false, 0, null);
				this.dispatchEvent(evt);
			} else {
				this.click();
			}
		});
	}
 	
 	$scope.deleteuploadfiles1 = function(filename) {
 	    $scope.tempfiles = [];
 	    $scope.tempfilename = [];
 	    $scope.csalogoFileName=[];
 	    angular.forEach($scope.files, function(row, index) {
 	        if (filename != row.name) {
 	            $scope.tempfiles.push(row);
 	        }
 	    });
 	    angular.forEach($scope.csalogoFiles, function(row, index) {
 	        if (filename != row.filename) {
 	            $scope.tempfilename.push(row);
 	            $scope.csalogoFileName.push('filePath/'+ row.filename);
 	        }
 	    });

 	    $scope.files = $scope.tempfiles;
 	    $scope.csalogoFiles = $scope.tempfilename;
 	    $scope.existingFiles=$scope.csalogoFileName;

 	}
 	 	
	$scope.$watchCollection('itSupport.raisedBy', function(newValue, oldValue) {
		if (newValue != null && newValue != undefined && newValue != '') {
			const selectedItem = $scope.employeeMasterList.find(item => item.id === newValue);
			if (selectedItem) {
				$scope.raisedByUser = selectedItem.text;
				const parts = selectedItem.text.split(" - ");
				$scope.raisedByUserName = parts[1];
			} else {
				$scope.raisedByUser = '';
				$scope.raisedByUserName = '';
			}
		} 
	});
 	
 	$scope.csaLogo=[];
 	$scope.upload = function() {
 		 if ($scope.files.length > 0) {
 	if($scope.files != ""){
 	            angular.forEach($scope.files, function(files, index) {
 	                var frmData = new FormData();
 	                frmData.append("file", files);
 	                //frmData.append("data", $stateParams.assessment_id);
 	                $.ajax({
 	                    type : "POST",
 	                    url :  "api/ITSupport/uploadfileItSupport",
 	                    data : frmData,
 	                    contentType : false,
 	                    processData : false,
 	                    success : function(result) {	
 	                    	console.log("imagePath",result);
 	                    	$scope.csaLogo.push(result.imgPath);
 	                    	if(editid != null && editid != ""){
 	                    		$scope.existingFiles.push(result.imgPath);
 	                    	}
 	    		            if (result.success) {
 	    		            	
 	    		            } else {
 	    		                logger.logError("Fail to Upload");
								$scope.check1 = false;
 	    		            }
 	    		        
 	                    }
 	                
 	                }); 
 	            });
 	           
 	}else{
 		logger.logError("Upload file should not empty");
		$scope.check1 = false;
 	}
 	           
 	        }
 	        /*else{
 	            logger.logError("Please choose a file and click upload button")
 	        }*/
 	       
 	    
 	    }
 	
 	
 	
 	
 	 $scope.checkValidation = function() {
	    	var alertmsg = "<ui><h4>Please fill the required fields</h4>";
	 		var msg = "";
	 		
	 		if ($scope.checkundefined($scope.itSupport.raisedBy)) {
	 	        msg = msg + "<li>Row : # Raised By :Field is required.</li>";
	 	        $scope.changecolor('raisedBy'); // Ensure your HTML element has id="raisedBy"
	 	    } else {
	 	        $scope.clearcolor('raisedBy');
	 	    }
	 		
	 		 if ($scope.checkundefined($scope.itSupport.module)) {
		            msg = msg + "<li>Row : # Module :Field is required.</li>";
		            $scope.changecolor('module');
		        }else{
		        	$scope.clearcolor('module');
		        }
	 		if ($scope.checkundefined($scope.itSupport.subject)) {
	            msg = msg + "<li>Row : # Subject :Field is required.</li>";
	            $scope.changecolor('subject');
	        }else{
	        	$scope.clearcolor('subject');
	        }
 	 		if ($scope.checkundefined($scope.itSupport.assignedTo)) {
	            msg = msg + "<li>Row : # Assigned To :Field is required.</li>";
	            $scope.changecolor('assignedTo');
	        }else{
	        	$scope.clearcolor('assignedTo');
	        }
	 		 
	 	
	    }

	    $scope.checkundefined = function(value) {
	 		var invalid = false;
	 		if (value == undefined || value == 'undefined'
	 				|| value == null || value == 'null'
	 				|| value == '') {
	 			invalid = true;
	 		}
	 		return invalid;
	 		

	 	}
	     $scope.changecolor = function(id) {
	 		$('#' + id + ' .selectivityId').find('input').css(
	 				"border-color", "red");
	 		;

	 	}
	 	$scope.clearcolor = function(id) {
	 		$('#' + id + ' .selectivityId').find('input').css(
	 				"border-color", "#e8dddd");
	 		;

	 	}
	 	
 	
 	
 	
 	
 	
 	
 	
 	$scope.check1 = false;
 	
 	$scope.SaveWithUpload=function(ITSupportForm){
 	    var keys = Object.keys(CKEDITOR.instances);
        $scope.itSupport.description = CKEDITOR.instances[keys[0]].getData();
        //$scope.itSupport.description = CKEDITOR.instances.description.getData();
        
 		var msg = $scope.checkValidation();
 	   	if (!$scope.checkundefined(msg)) {
 				logger.logError(msg);
 				$scope.check1 = false;
 	   	}
 	   	else{
 		console.log("SaveWithUpload");
		$scope.check1 = true;
 		  $scope.upload();
 		  //$scope.uploadMultiple();
 		  $timeout(function() {
 			  
 			  if($scope.files.length ==$scope.csaLogo.length){
 				  $scope.save(ITSupportForm);  
 			  }
 			  else{
 				  $timeout(function() {
 					   if($scope.files.length ==$scope.csaLogo.length){
 						  $scope.save(ITSupportForm);  
 					  }
 					  }, 1000); 
 			  }
 			 
 		    }, 1000);
 		 	
 	   }
 		 
 		
 	}
 	
 	 
//	 $http.get("api/ITSupport/WaitUserConfirmCountList").success(function(response) {
//    	 console.log("WaitUserConfirmCountList",response);
//       $scope.addcount = response.waitUserConfirmCount;
//       console.log("addcount",$scope.addcount);
//     });
// 	
//     
	 
//	 $scope.userId=$('#empId').val();
//	 console.log("userId111111",$scope.userId);
//	 empId

 	$scope.removeSpecialValuesinEmails = function (emailID) {

 	    if (!emailID) {
 	        return '';
 	    } 
 	    var emails; 
 	    // ui-select multiple → array
 	    if (angular.isArray(emailID)) {
 	        emails = emailID.join(',');
 	    } 
 	    // already string
 	    else {
 	        emails = emailID.toString();
 	    } 
 	    emails = emails
 	        .replace(/\s+/g, '')
 	        .replace(/:+/g, ',')
 	        .replace(/;+|,+/g, ',')
 	        .replace(/,$/, '');

 	    return emails;
 	};
	
 	var addCCEmails;

    $scope.checkaddCCEmails = function () {

        var emails = $scope.itSupport.addCCEmails;

        // ui-select multiple → array check
        if (!emails || emails.length === 0) {
            return true;
        }

        // Convert array → comma-separated string
        addCCEmails = emails.join(',');

        // Cleanup
        addCCEmails = addCCEmails
            .replace(/\s+/g, '')
            .replace(/:+/g, ',')
            .replace(/;+|,+/g, ',')
            .replace(/,$/, '');

        console.log("addCCEmails+++++", addCCEmails);

        var emailArray = addCCEmails.split(',');

        console.log("emailArray++++", emailArray);

        for (var i = 0; i < emailArray.length; i++) {
            if (!checkEmail(emailArray[i])) {
                return false;
            }
        }

        return true;
    };
    function checkEmail(email) {
        var regExp = /^[-_a-zA-Z0-9]+(\.[-_a-zA-Z0-9]+)*@[a-zA-Z0-9-]+(\.[a-zA-Z0-9-]+)*(\.[a-zA-Z]{2,})$/;

        if (regExp.test(email)) {
            return true;
        } else {
            logger.logError("Please correct the email " + email);
            return false;
        }
    }
    function removeLastComma(strng) {
        if (!strng) return strng;
        return strng.replace(/,$/, '');
    }

    $scope.tagTransform = function (newTag) {
        // Basic email regex
        var emailRegexp = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
        
        if (emailRegexp.test(newTag)) {
            return { id: newTag };
        } else {
            // Returning null prevents the tag from being created if it's not a valid email
            return null; 
        }
    };
	    
   $scope.save =function(ITSupportForm){
	   // Get the current date and time in Dubai timezone
	   const nowInDubai = new Date().toLocaleString("en-US", {
		   timeZone: "Asia/Dubai"
	   });

	   // Convert the string back to a Date object
	   const dubaiDate = new Date(nowInDubai);

	   // Format the date to DD/MM/YYYY HH:mm:ss
	   const day = String(dubaiDate.getDate()).padStart(2, '0');
	   const month = String(dubaiDate.getMonth() + 1).padStart(2, '0'); // Month is zero-based
	   const year = dubaiDate.getFullYear();
	   const hours = String(dubaiDate.getHours()).padStart(2, '0');
	   const minutes = String(dubaiDate.getMinutes()).padStart(2, '0');
	   const seconds = String(dubaiDate.getSeconds()).padStart(2, '0');

	   // Construct the formatted date string
	   const formattedDateTime = `${day}/${month}/${year} ${hours}:${minutes}:${seconds}`;
	   
	   var checkAddCCEmails = true;
	   if ($scope.itSupport.addCCEmails != null && $scope.itSupport.addCCEmails != '' && $scope.itSupport.addCCEmails != undefined) {
        	checkAddCCEmails = $scope.checkaddCCEmails();
        	$scope.itSupport.addCCEmails = $scope.removeSpecialValuesinEmails($scope.itSupport.addCCEmails);
		}   
       
       if (checkAddCCEmails) {
	
       if($scope.addcount > 0 && $scope.empId != 'M001' && $scope.empId != 'M022'){
           
         logger.logError("Sorry, You are not allowed to raise new ticket as old tickets are waiting for your confirmation !");
		 $scope.check1 = false;
         
     }else{
        if($scope.itSupport.module !='' && $scope.itSupport.module !=null && $scope.itSupport.module != undefined){
           $scope.check1 = true;
           $scope.formurl = ITSupportForm;
           $scope.itSupport.csaLogo = $scope.csaLogo.toString();
               if (new validationService().checkFormValidity(ITSupportForm)) {
            	   if (!$scope.itSupport.status) { $scope.itSupport.status = 'Open'; }
            	   if (!$scope.itSupport.raisedBy) { $scope.itSupport.raisedBy = $scope.userId; }
            	   var remarkText = $scope.itSupport.status;

           	    if ($scope.itSupport.remarks && $scope.itSupport.remarks.trim() !== '') {
           	        remarkText += " - " + $scope.itSupport.remarks;
           	    }

           	    if ($scope.userId == 'E001') {
           	        $scope.itSupport.remarks = "[" + formattedDateTime + "] - " +
           	            $scope.raisedByUser + ": " + remarkText + "<br>";
           	    } else {
           	        $scope.itSupport.remarks = "[" + formattedDateTime + "] - " +
           	            $scope.userId + "-" + $scope.userName + ": " + remarkText + "<br>";
           	    }
			 $scope.itSupport.moduleHead=$scope.moduleHead;
            $scope.itSupport.moduleHeadMailId = $scope.moduleHeadMailId
            $scope.itSupport.raisedByUser = $scope.raisedByUser;
            $scope.itSupport.raisedByUserName = $scope.raisedByUserName;
            /* if($scope.itSupport.module == "" || $scope.itSupport.module == undefined || 
                     $scope.itSupport.module == null){
                 $scope.itSupport.assignedTo = 31;
             }*/
            // --- PREPARE DATA FOR BACKEND ---
            // 1. Create a copy of the object
            var dataToSave = angular.copy($scope.itSupport);
            
            // 2. Convert CC Emails Array to String for Java
            if (Array.isArray(dataToSave.addCCEmails)) {
                dataToSave.addCCEmails = dataToSave.addCCEmails.join(",");
            }
       
            $http.post("api/ITSupport/save", dataToSave).success(function(response) {
                 if (response.success == true) {
                      $scope.check1 = true;
                     logger.logSuccess("Saved Successfully!");
                     $scope.cancel();
                 } else {
                     $scope.check1 = false;           
                     
                 }
             })
           }
           else{
               $scope.check1 = false;
              toaster.pop('error', "Please fill the required fields", 
                       logger.getErrorHtmlNew(ITSupportForm.$validationSummary), 5000, 'trustedHtml');
          
           }
            }else{
                logger.logError("Please Select Module..!!");
				$scope.check1 = false;
                } 
     }
		} else {
                logger.logError("Please check the Additional CC Email..!!");
		}
        
     } 
     
   $scope.statusenable = false;
	 $scope.empId=$('#userId').val();
//	 alert( $scope.empId);
	 if($scope.empId == 'M001' || $scope.empId == 'M022'){
	 	$scope.statusenable = true;
	 }else{
	 	$scope.statusenable = false;
	 }
     //edit

      if(editid != null && editid != ""){
     	$scope.edit = true;
     	var url = 'api/ITSupport/edit?supportId='+editid;
         $http.get(url).success(function(result) {
     	    	console.log("edit result",result);
     	    	$scope.editSupport = result;
     	    	$scope.itSupport.requestDate= result.supportBean.requestDate;
     	    	$scope.itSupport.issueType= result.supportBean.issueType;
     	    	$scope.itSupport.modeofReq= result.supportBean.modeofReq;
     	    	$scope.itSupport.subject= result.supportBean.subject;
     	    	$scope.itSupport.timeTakenDays= result.supportBean.timeTakenDays;
     	    	$scope.itSupport.timeTakenHours= result.supportBean.timeTakenHours;
     	    	$scope.itSupport.worklogRows = result.supportBean.worklogRows || [];
		    	$scope.itSupport.rcaForm = result.supportBean.rcaForm || null;
		    	$scope.rebuildRcaFiles();
     	    	$scope.itSupport.description= result.supportBean.description;
     	    	$scope.itSupport.addCCEmails= result.supportBean.addCCEmails;

     	    	if (result.supportBean.addCCEmails) {
     	    	    // 1. Split the comma-separated string into an array
     	    	    var selectedEmails = result.supportBean.addCCEmails.split(',');

     	    	    $scope.itSupport.addCCEmails = selectedEmails.map(function (email) {
     	    	        var trimmedEmail = email.trim();

     	    	        // 2. CHECK: Does this email exist in the dropdown list?
     	    	        var exists = $scope.additionalCCMailList.some(function(item) {
     	    	            return item.id === trimmedEmail;
     	    	        });

     	    	        // 3. If it does NOT exist, push it into the list so ui-select can render it
     	    	        if (!exists && trimmedEmail !== "") {
     	    	            $scope.additionalCCMailList.push({
     	    	                id: trimmedEmail
     	    	            });
     	    	        }

     	    	        return trimmedEmail;
     	    	    });

     	    	} else {
     	    	    $scope.itSupport.addCCEmails = [];
     	    	}
     	    	
                $timeout(function() {
                    try {
                        if (typeof CKEDITOR === 'undefined' || !CKEDITOR.instances) return;
                        var keys = Object.keys(CKEDITOR.instances);
                        if (!keys.length || !CKEDITOR.instances[keys[0]]) return;
                        $scope.itSupport.description = CKEDITOR.instances[keys[0]].setData(result.supportBean.description);
                    } catch (e) { console && console.warn && console.warn('[ITSupport] CKEDITOR set failed', e); }
                 }, 2000, false);
     	        
     	    	 /*$timeout(function() {
                     //CKEDITOR.replace('description');
                    $scope.itSupport.description = CKEDITOR.instances.description.setData(result.supportBean.description);
                    }, 2000, false);*/
     	    	 
     	    	$scope.itSupport.assignedTo= result.supportBean.supportTeamId;
     	    	$scope.itSupport.assignedToName= result.supportBean.assignedTo;

     	    	$scope.itSupport.raisedBy= result.supportBean.raisedBy;
     	    	// Prefer backend-supplied display, then client-side lookup, then raw id
     	    	$scope.itSupport.raisedByDisplay = result.supportBean.raisedByDisplay
     	    			|| $scope.formatEmployee(result.supportBean.raisedBy)
     	    			|| result.supportBean.raisedBy;
     	    	$scope.itSupport.status= result.supportBean.status;
     	    	$scope.itSupport.supportId=editid;
     	    	//$scope.itSupport.remarks=result.supportBean.remarks;
     	    	$scope.ExistingRemark= result.supportBean.remarks;
     	    	  var _ex = document.getElementById('exremark');
     	    	  if (_ex) { _ex.innerHTML = ($scope.ExistingRemark || '') + "<br>"; }
     	    	 $scope.itSupport.ticketNumber= result.supportBean.ticketNumber;
     	    	 $scope.itSupport.timeTakenDays = result.supportBean.timeTakenDays || 0;
                $scope.itSupport.timeTakenHours = result.supportBean.timeTakenHours || 0.0;
                $scope.itSupport.worklogRows = result.supportBean.worklogRows || [];
     	    	 
     	    	//$scope.itSupport.fixReason= result.supportBean.fixReason;
     	        //     $timeout(function() {
     	             // CKEDITOR.replace('fixReason');
     	              //$scope.itSupport.fixReason = CKEDITOR.instances.fixReason.setData(result.supportBean.fixReason);
     	          //  }, 2000, false);
     	             
     	    	$scope.itSupport.assignedToSupportTeam= parseInt(result.supportBean.assignedToSupportTeam);
     	        $scope.itSupport.firstStatusDate= result.supportBean.firstStatusDate;
     	        $scope.itSupport.secondStatusDate= result.supportBean.secondStatusDate;
     	        $scope.itSupport.thirdStatusDate= result.supportBean.thirdStatusDate;
     	                
     	    	$scope.itSupport.issueFlag= result.supportBean.issueFlag;
     	    	$scope.itSupport.timelineDateComplete= result.supportBean.timelineDateComplete;
     	    	$scope.itSupport.module= result.supportBean.module;
     	    	$scope.itSupport.moduleHead= result.supportBean.moduleHead;
     	    	$scope.itSupport.regionalHead= result.supportBean.regionalHead;
     	    	$scope.isAgent = result.supportBean.isAgent;
     	    	if($scope.isAgent=='Y'){
     	    		$scope.isAgent = true;
     	    	}else if($scope.isAgent=='N'){
     	    		$scope.isAgent = false;
     	    	}
     	    	$scope.itSupport.csaLogo= result.supportBean.csaLogo;
     	    	
     	    	 $scope.csalogoFilestemp=result.supportBean.csaLogo.split(",");
     	    	 console.log("$scope.csalogoFiles",$scope.csalogoFiles);
     	    	 $scope.existingFiles = $scope.csalogoFilestemp;
     	    	console.log("$scope.existingFiles",$scope.existingFiles);
     	    	  $scope.csalogoFiles=[];
     	    	 angular.forEach($scope.csalogoFilestemp, function(files, index) {

     	    	    var str = files.split("/");

     	    	    $scope.csalogoFiles.push({
     	    	        filename: str[str.length - 1],
     	    	        filepath: '',
     	    	        isNew: false  
     	    	    });

     	    	});
     	    	 console.log("$scope.csalogoFiles111",$scope.csalogoFiles);
      	    });    	
     }
      
    /*  $scope.update = function(){
    	  $scope.itSupport.remarks =  $scope.userId+": "+$scope.itSupport.remarks + "<br>";
    	 var remark = $scope.ExistingRemark +$scope.itSupport.remarks;
      }
      */
      
      
  	$scope.updateWithUpload=function(ITSupportForm){
		if ($scope.userId == 'E1385') {
 				logger.logError("Your login is restricted to update!");
		} else {			
        var keys = Object.keys(CKEDITOR.instances);
        $scope.itSupport.description = CKEDITOR.instances[keys[0]].getData();
        
        // RCA is MANDATORY for an applicable ticket (E001 + Technical Issue/Report an Issue + Waiting for User Confirmation)
        if ($scope.isRcaApplicable()) {
            var rcaMissing = $scope.rcaMandatoryFields();
            if (rcaMissing.length > 0) {
                var rcaTd = parseFloat($scope.itSupport.timeTakenDays) || 0;
                var rcaTh = parseFloat($scope.itSupport.timeTakenHours) || 0;
                if (rcaTd <= 0 && rcaTh <= 0) {
                    logger.logError("RCA is mandatory for 'Waiting for User Confirmation'. First add the Time Sheet (Time taken to complete), then open the RCA Form and complete it.");
                } else if (!$scope.rcaHasData()) {
                    logger.logError("RCA is mandatory when status is 'Waiting for User Confirmation'. Please open the RCA Form and complete it.");
                } else {
                    logger.logError("Please complete the mandatory RCA fields before updating: " + rcaMissing.join(', '));
                }
                return;
            }
        }        
        
        if (!$scope.validateTimeTakenMandatory()) { return; }
  	  //$scope.itSupport.description = CKEDITOR.instances.description.getData();
 		var msg = $scope.checkValidation();
 	   	if (!$scope.checkundefined(msg)) {
 				logger.logError(msg);
 	   	}
 	   	else{
 		console.log("SaveWithUpload");
 		  $scope.check1 = true;
 		  $scope.csaLogo = [];
 		  var uploadFileCount = $scope.files.length;
 		  $scope.upload();
 		  //$scope.uploadMultiple();
 		  $timeout(function() {

 			  if(uploadFileCount ==$scope.csaLogo.length){
 				  $scope.files = [];
 				  $scope.update(ITSupportForm);
 			  }
 			  else{
 				  $timeout(function() {
 					   if(uploadFileCount ==$scope.csaLogo.length || $scope.edit){
 						  $scope.files = [];
 						  $scope.update(ITSupportForm);
 					  }
 					  }, 1000);
 			  }

 		    }, 1000);

 	   	}
		}
 		 
 		
 	}
      
      //update
      $scope.update = function(ITSupportForm) {
	// Get the current date and time in Dubai timezone
	   const nowInDubai = new Date().toLocaleString("en-US", {
		   timeZone: "Asia/Dubai"
	   });

	   // Convert the string back to a Date object
	   const dubaiDate = new Date(nowInDubai);

	   // Format the date to DD/MM/YYYY HH:mm:ss
	   const day = String(dubaiDate.getDate()).padStart(2, '0');
	   const month = String(dubaiDate.getMonth() + 1).padStart(2, '0'); // Month is zero-based
	   const year = dubaiDate.getFullYear();
	   const hours = String(dubaiDate.getHours()).padStart(2, '0');
	   const minutes = String(dubaiDate.getMinutes()).padStart(2, '0');
	   const seconds = String(dubaiDate.getSeconds()).padStart(2, '0');

	   // Construct the formatted date string
	   const formattedDateTime = `${day}/${month}/${year} ${hours}:${minutes}:${seconds}`;
	   
	   
	   var checkAddCCEmails = true;
	   if ($scope.itSupport.addCCEmails != null && $scope.itSupport.addCCEmails != '' && $scope.itSupport.addCCEmails != undefined) {
        	checkAddCCEmails = $scope.checkaddCCEmails();
        	$scope.itSupport.addCCEmails = $scope.removeSpecialValuesinEmails($scope.itSupport.addCCEmails);
		}   
       if (checkAddCCEmails) {
          $scope.csaLogo=$scope.existingFiles;
    	 if($scope.csaLogo!="" && $scope.csaLogo!=null)
    		 {
    		 $scope.itSupport.csaLogo = $scope.csaLogo.toString();
    		 }
   	   
   	   console.log("$scope.itSupport",$scope.itSupport);
   	   console.log("$scope.csaLogo.toString()",$scope.csaLogo.toString());
   	 console.log("$scope.itSupport.csaLogo",$scope.itSupport.csaLogo);

    	  //$scope.itSupport.csaLogo = $scope.existingFiles.toString();
    	  if (new validationService().checkFormValidity(ITSupportForm)) {
    		  
    		  $scope.itSupport.remarks = "[" + formattedDateTime + "] - " + 
			    $scope.userId + "-" + $scope.userName + ": " + 
			    $scope.itSupport.status + 
			    ($scope.itSupport.remarks && $scope.itSupport.remarks.trim() !== '' ? " - " + $scope.itSupport.remarks : "") 
			    + "<br>";
      	$scope.itSupport.remarks = $scope.ExistingRemark +$scope.itSupport.remarks;

        //    $scope.itSupport.fixreason =  $scope.userId+": "+$scope.itSupport.fixreason + "<br>";
          //$scope.itSupport.fixreason = $scope.ExistingFixFeason +$scope.itSupport.fixreason;
          
			// 1. Create a copy so the multi-select UI doesn't break
			    var dataToUpdate = angular.copy($scope.itSupport);

			    // 2. Convert the Array to a String for the Backend
			    if (Array.isArray(dataToUpdate.addCCEmails)) {
			        dataToUpdate.addCCEmails = dataToUpdate.addCCEmails.join(",");
			    }
			    if ($scope.itSupport.issueType === "New User Creation" && 
			    	    (!$scope.itSupport.csaLogo || $scope.itSupport.csaLogo.trim() === "")) {

			    	    logger.logError("Please Upload New User Sample File..!!");
			    	    return;
			    	}
			 
     	 $http.post('api/ITSupport/update',dataToUpdate).success(function(result) {    	
     		 console.log(result);
              if (result.success) {
                  logger.logSuccess("Updated Successfully!");
                  $state.go("app.master.user.itsupport");
              } else {
                  logger.logError(result.message);
              }             
          });   
    	  }else{
    		  toaster.pop('error', "Please fill the required fields", 
                      logger.getErrorHtmlNew(ITSupportForm.$validationSummary), 5000, 'trustedHtml');
    	  }
    	  } else {
                logger.logError("Please check the Additional CC Email..!!");
		}
     }; 
     
     // ===== RCA popup (E001 only - Technical Issue / Waiting for User Confirmation) =====
     $scope.showRcaModal = false;
     $scope.rcaFiles = [];
     $scope.rcaSelectedFile = null;

     $scope.rebuildRcaFiles = function() {
         $scope.rcaFiles = [];
         var rca = $scope.itSupport.rcaForm;
         if (rca && rca.attachment) {
             angular.forEach(rca.attachment.split(','), function(name) {
                 if (name && name.trim() !== '') {
                     var parts = name.split('/');
                     $scope.rcaFiles.push({ filename: parts[parts.length - 1] });
                 }
             });
         }
     };
     

     // Issue types (in addition to status = Waiting for User Confirmation + E001) for which the RCA form applies
     $scope.rcaIssueTypes = ['Technical Issue', 'Report an Issue'];
     $scope.isRcaApplicable = function() {
         return $scope.userId == 'M001'
             && $scope.rcaIssueTypes.indexOf($scope.itSupport.issueType) !== -1
             && $scope.itSupport.status == 'Waiting for User Confirmation';
     };

     $scope.openRcaModal = function() {
         // "How many hours effort" is taken from "Time taken to complete" - require the Time Sheet first
         var td = parseFloat($scope.itSupport.timeTakenDays) || 0;
         var th = parseFloat($scope.itSupport.timeTakenHours) || 0;
         if (td <= 0 && th <= 0) {
             logger.logError("Please add the Time Sheet (Time taken to complete) before opening the RCA. 'How many hours effort' is taken from there.");
             return;
         }
         if (!$scope.itSupport.rcaForm) { $scope.itSupport.rcaForm = {}; }
         var rca = $scope.itSupport.rcaForm;
         // Prefill header from the ticket when blank
         if (!rca.ticketNumber) { rca.ticketNumber = $scope.itSupport.ticketNumber; }
         if (!rca.rcaDate) { rca.rcaDate = $scope.worklogToday(); }
         if (!rca.issueReportedDate) { rca.issueReportedDate = $scope.itSupport.requestDate; }
         if (!rca.mode) { rca.mode = 'IT Support'; }
         // Default numeric impact / test-case fields to zero (keep any saved value)
         if (rca.recordsAffected == null) { rca.recordsAffected = 0; }
         if (rca.financialImpactUsd == null) { rca.financialImpactUsd = 0; }
         if (rca.testCasesExecuted == null) { rca.testCasesExecuted = 0; }
         // Issue Fixed By is always the current "Assigned to Support" user (read-only)
         rca.issueFixedBy = $scope.itSupport.assignedToSupportTeam;
         // Normalize the developer id to a number so it matches the numeric dropdown option ids
         // (it comes back from the DB as a string, which would otherwise show blank on reopen)
         if (rca.lastCommittedDeveloper != null && String(rca.lastCommittedDeveloper).trim() !== '') {
             rca.lastCommittedDeveloper = parseInt(rca.lastCommittedDeveloper, 10);
         }
         // "How many hours effort" is derived from Time taken to complete (1 day = 8 effort hours); read-only
         rca.effortHours = (td * 8) + th;
         $scope.rebuildRcaFiles();
         $scope.showRcaModal = true;
     };

     $scope.closeRcaModal = function() {
         $scope.showRcaModal = false;
     };

     // Mandatory RCA fields - returns the list of missing field labels
     $scope.rcaMandatoryFields = function() {
         var rca = $scope.itSupport.rcaForm || {};
         var isEmpty = function(v) { return v === undefined || v === null || (typeof v === 'string' && v.trim() === ''); };
         var missing = [];
         if (isEmpty(rca.issueDescription)) { missing.push('Issue Description'); }
         if (isEmpty(rca.lastCommittedDeveloper)) { missing.push('Last Code Committed Developer'); }
         if (isEmpty(rca.lastCommittedDate)) { missing.push('Last Committed Date'); }
         if (isEmpty(rca.rootCause)) { missing.push('Root Cause / Reason for the issue'); }
         if (isEmpty(rca.issueFixedBy)) { missing.push('Issue Fixed By'); }
         if (isEmpty(rca.issueFixedDate)) { missing.push('Issue Fixed Date'); }
         if (rca.effortHours === undefined || rca.effortHours === null || rca.effortHours === '') { missing.push('How many hours effort'); }
         if (isEmpty(rca.repeatedIssue)) { missing.push('Repeated Issue'); }
         if (isEmpty(rca.fixApplied)) { missing.push('Fix Applied'); }
         if (isEmpty(rca.testCasesAttached)) { missing.push('Test Cases attached'); }
         if (isEmpty(rca.testerName)) { missing.push('Tester Name'); }
         if (isEmpty(rca.movedTo)) { missing.push('Moved to UAT or Directly to production'); }
         if (rca.movedTo === 'Directly to Production' && isEmpty(rca.reasonDirectProduction)) { missing.push('Reason for moving directly to production'); }
         var hasAttach = ($scope.rcaFiles && $scope.rcaFiles.length > 0) || (rca.attachment && String(rca.attachment).trim() !== '');
         if (rca.testCasesAttached === 'Yes' && !hasAttach) { missing.push('Attachment (required when Test Cases attached = Yes)'); }
         return missing;
     };

     // True when the user has entered any RCA content (used to enforce completeness on ticket Update)
     $scope.rcaHasData = function() {
         var rca = $scope.itSupport.rcaForm;
         if (!rca) { return false; }
         // Auto-filled / auto-defaulted fields (issueFixedBy, effortHours, recordsAffected,
         // financialImpactUsd, testCasesExecuted) are excluded - they must not by themselves mark the RCA as "started".
         var keys = ['lastCommittedDeveloper', 'lastCommittedDate', 'rootCause', 'issueFixedDate',
             'repeatedIssue', 'fixApplied', 'issueDescription',
             'capa', 'testCasesAttached', 'testerName', 'movedTo', 'reasonDirectProduction', 'attachment'];
         for (var i = 0; i < keys.length; i++) {
             var v = rca[keys[i]];
             if (v !== undefined && v !== null && String(v).trim() !== '') { return true; }
         }
         return false;
     };

     $scope.saveRca = function() {
         if (!$scope.itSupport.rcaForm) { $scope.itSupport.rcaForm = {}; }
         var missing = $scope.rcaMandatoryFields();
         if (missing.length > 0) {
             logger.logError("Please fill the mandatory RCA fields: " + missing.join(', '));
             return;
         }
         // Stage the chosen file names onto the RCA bean (sent with the ticket Update)
         $scope.itSupport.rcaForm.attachment = $scope.rcaFiles.map(function(f) { return f.filename; }).join(',');
         $scope.showRcaModal = false;
         logger.logSuccess("RCA saved. Click Update on the ticket to persist the changes.");
     };

     // RCA file upload (separate from the ticket attachment)
     $rootScope.uploadRcaFile = function(element) {
         if (element.files && element.files.length > 0) {
             $scope.rcaSelectedFile = element.files[0];
         }
     };

     $scope.addRcaImage = function() {
         if ($scope.checkundefined($scope.rcaSelectedFile)) {
             logger.logError("Please select the file");
             return;
         }
         var frmData = new FormData();
         frmData.append("file", $scope.rcaSelectedFile);
         // Validate first (same safety as the ticket attachment), then upload
         $.ajax({
             type: "POST",
             url: "app/commonUtility/validateFile",
             data: frmData,
             contentType: false,
             processData: false,
             success: function(result) {
                 if (!result.success) {
                     logger.logError(result.message);
                     return;
                 }
                 var upData = new FormData();
                 upData.append("file", $scope.rcaSelectedFile);
                 $.ajax({
                     type: "POST",
                     url: "api/ITSupport/uploadfileItSupport",
                     data: upData,
                     contentType: false,
                     processData: false,
                     success: function(res) {
                         $timeout(function() {
                             if (res && res.imgPath) {
                                 $scope.rcaFiles.push({ filename: res.imgPath });
                                 $scope.rcaSelectedFile = null;
                                 angular.element('#rcaAttachment').val('');
                             } else {
                                 logger.logError("Fail to Upload");
                             }
                         });
                     }
                 });
             }
         });
     };

     $scope.deleteRcaFile = function(idx) {
         $scope.rcaFiles.splice(idx, 1);
     };
         
});
