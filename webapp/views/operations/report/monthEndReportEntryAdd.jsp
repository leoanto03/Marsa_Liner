<script>
$(document).ready(function()
        {   
            $(".mnthYear").datepicker({
                dateFormat: 'MM yy',
                changeMonth: true,
                changeYear: true,
                showButtonPanel: true,

                onClose: function(dateText, inst) {
                    var month = $("#ui-datepicker-div .ui-datepicker-month :selected").val();
                    var year = $("#ui-datepicker-div .ui-datepicker-year :selected").val();
                    $(this).val($.datepicker.formatDate('MM yy', new Date(year, month, 1)));
                }
            });

            $(".mnthYear").focus(function () {
                $(".ui-datepicker-calendar").hide();
                $("#ui-datepicker-div").position({
                    my: "center top",
                    at: "center bottom",
                    of: $(this)
                });
            });
        });
 
   
</script>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<form class="form-horizontal" name="monthendreportform" >
				<div class="row">
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
	<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">Vessel </label> 
								<div class="col-md-5">
										<selectivity list="vesselList" ng-model="monthendreport.vesselCode" property="monthendreport.vesselCode"
										id="vesselCode" object="vesselCode" name="vesselCode" ></selectivity>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-6 control-label">Month & Year</label>
								<div class="col-md-3">
									<select class="form-control input-sm"
										ng-model="temp.year"
										ng-options="yr.id as yr.text for yr in finYearList"
										name="fromYear" friendly-name="From Year"
										validation="required">
										<option value="">Select</option>
									</select>
								</div>
								<div class="col-md-3">
									<select class="form-control input-sm"
										ng-model="monthendreport.month"
										ng-options="yr.id as yr.text for yr in finMonthList"
										name="fromMonth" friendly-name="From Month"
										validation="required">
										<option value="">Select</option>
									</select>
								</div>
							</div>
							
							
							<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">Passage-Hrs</label> 
								<div class="col-md-5">
									<input type="text" class="number-only form-control input-sm" name="passageHrs" form-name="monthendreportform"
										ng-model="monthendreport.passageHrs" validation="number"
										 maxlength="20" ng-pattern-restrict="^[0-9.-]*$">
								</div>
							</div>
							<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">Passage-Fuel</label> 
								<div class="col-md-5">
									<input type="text" class="number-only form-control input-sm" name="passageFuel" form-name="monthendreportform"
										 ng-model="monthendreport.passageFuel" validation="number"
										 maxlength="20"  ng-pattern-restrict="^[0-9.-]*$">
								</div>
							</div>
							<!-- 	<div class="form-group" ng-if="templateId == 'monthEndReportTemp3Id' || templateId == 'monthEndReportTemp4Id'">
								<label class="control-label col-md-6 col-lg-6">Passage-DO</label> 
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="passageDo"
										ng-model="monthendreport.passageDo"
										 maxlength="20">
								</div>
							</div>
							
								<div class="form-group" ng-if="templateId == 'monthEndReportTemp3Id' || templateId == 'monthEndReportTemp4Id'">
								<label class="control-label col-md-6 col-lg-6">Passage-HFO</label> 
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="passageHfo"
										ng-model="monthendreport.passageHfo"
										 maxlength="20">
								</div>
							</div> -->
								<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">Passage-Rate</label> 
								<div class="col-md-5">
									<input type="text" class="number-only form-control input-sm" name="passageRate"
										ng-model="monthendreport.passageRate| number : 2" disabled="disabled"  ng-pattern-restrict="^[0-9.-]*$"
										 maxlength="20">
								</div>
							</div>
					<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">Manoevering-Hrs</label> 
								<div class="col-md-5">
									<input type="text" class="number-only form-control input-sm" name="manoeveringHrs" form-name="monthendreportform"
										ng-model="monthendreport.manoeveringHrs" validation="number"  ng-pattern-restrict="^[0-9.-]*$"
										 maxlength="20">
								</div>
							</div>
						<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">Manoevering-Fuel</label> 
								<div class="col-md-5">
									<input type="text" class="number-only form-control input-sm" name="manoeveringFuel" form-name="monthendreportform"
										ng-model="monthendreport.manoeveringFuel" validation="number"  ng-pattern-restrict="^[0-9.-]*$"
										 maxlength="20">
								</div>
							</div>
							
							<!-- 	<div class="form-group" ng-if="templateId == 'monthEndReportTemp3Id'  || templateId == 'monthEndReportTemp4Id'">
								<label class="control-label col-md-6 col-lg-6">Manoevering-DO</label> 
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="manoeveringDo"
										ng-model="monthendreport.manoeveringDo"
										 maxlength="20">
								</div>
							</div>
							
								<div class="form-group" ng-if="templateId == 'monthEndReportTemp3Id' || templateId == 'monthEndReportTemp4Id'">
								<label class="control-label col-md-6 col-lg-6">Manoevering-HFO</label> 
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="manoeveringHfo"
										ng-model="monthendreport.manoeveringHfo"
										 maxlength="20">
								</div>
							</div>
							 -->
							<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">Manoevering-Rate</label> 
								<div class="col-md-5">
									<input type="text" class="number-only form-control input-sm" name="manoeveringRate" 
										ng-model="monthendreport.manoeveringRate| number : 2" disabled="disabled"  ng-pattern-restrict="^[0-9.-]*$"
										 maxlength="20">
								</div>
							</div>
				<!-- 		<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">Anchorage-Hrs</label> 
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="anchorageHrs"
										ng-model="monthendreport.anchorageHrs"
										 maxlength="20">
								</div>
							</div>
								<div class="form-group" ng-if="templateId == 'monthEndReportTemp1Id' || templateId == 'monthEndReportTemp2Id'">
								<label class="control-label col-md-6 col-lg-6">Anchorage-Fuel</label> 
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="anchorageFuel"
										ng-model="monthendreport.anchorageFuel"
										 maxlength="20">
								</div>
							</div>
							
									<div class="form-group" ng-if="templateId == 'monthEndReportTemp3Id' || templateId == 'monthEndReportTemp4Id'">
								<label class="control-label col-md-6 col-lg-6">Anchorage-DO</label> 
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="anchorageDo"
										ng-model="monthendreport.anchorageDo"
										 maxlength="20">
								</div>
							</div>
							
									<div class="form-group" ng-if="templateId == 'monthEndReportTemp3Id' || templateId == 'monthEndReportTemp4Id'">
								<label class="control-label col-md-6 col-lg-6">Anchorage-HFO</label> 
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="anchorageHfo"
										ng-model="monthendreport.anchorageHfo"
										 maxlength="20">
								</div>
							</div>
							
							<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">Anchorage-Rate</label> 
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="anchorageRate"
										ng-model="monthendreport.anchorageRate"
										 maxlength="20">
								</div>
							</div>
                                         <div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">Port-Hrs</label> 
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="portHrs"
										ng-model="monthendreport.portHrs"
										 maxlength="20">
								</div>
							</div>
							<div class="form-group" ng-if="templateId == 'monthEndReportTemp1Id' || templateId == 'monthEndReportTemp2Id'">
								<label class="control-label col-md-6 col-lg-6">Port-Fuel</label> 
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="portFuel"
										ng-model="monthendreport.portFuel"
										 maxlength="20">
								</div>
							</div>
										<div class="form-group" ng-if="templateId == 'monthEndReportTemp3Id' || templateId == 'monthEndReportTemp4Id'">
								<label class="control-label col-md-6 col-lg-6">Port-DO</label> 
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="portDo"
										ng-model="monthendreport.portDo"
										 maxlength="20">
								</div>
							</div>
							
										<div class="form-group" ng-if="templateId == 'monthEndReportTemp3Id' || templateId == 'monthEndReportTemp4Id'">
								<label class="control-label col-md-6 col-lg-6">Port-HFO</label> 
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="portHfo"
										ng-model="monthendreport.portHfo"
										 maxlength="20">
								</div>
							</div>
							
							
							<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">Port-Rate</label> 
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="portRate"
										ng-model="monthendreport.portRate"
										 maxlength="20">
								</div>
							</div>	 -->	
							
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							  
						         <div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">Distance</label> 
								<div class="col-md-5">
									<input type="text" class="number-only form-control input-sm" name="distance" form-name="monthendreportform"
										ng-model="monthendreport.distance" validation="number"  ng-pattern-restrict="^[0-9.-]*$"
										 maxlength="20">
								</div>
							</div>
							<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">Speed</label> 
								<div class="col-md-5">
									<input type="text" class="number-only form-control input-sm" name="speed" disabled="disabled"
										ng-model="monthendreport.speed| number : 2"   ng-pattern-restrict="^[0-9.-]*$"
										 maxlength="20">
								</div>
							</div>
							<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">Slip</label> 
								<div class="col-md-5">
									<input type="text" class="number-only form-control input-sm" name="slip" form-name="monthendreportform"
										ng-model="monthendreport.slip" validation="number"  ng-pattern-restrict="^[0-9.-]*$"
										 maxlength="20">
								</div>
							</div>	
							<!--  <div class="form-group" ng-if="templateId == 'monthEndReportTemp2Id'">
								<label class="control-label col-md-6 col-lg-6">Flow Meter- M.E</label> 
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="foFlowMeterMe"
										ng-model="monthendreport.foFlowMeterMe"
										 maxlength="20">
								</div>
							</div>
							<div class="form-group" ng-if="templateId == 'monthEndReportTemp2Id'">
								<label class="control-label col-md-6 col-lg-6">Flow Meter-M.E Con</label> 
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="foFlowMeterMeCon"
										ng-model="monthendreport.foFlowMeterMeCon"
										 maxlength="20">
								</div>
							</div>
							
									<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">Flow Meter-A.E </label> 
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="foFlowMeterAe"
										ng-model="monthendreport.foFlowMeterAe"
										 maxlength="20">
								</div>
							</div>
							
								<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">Flow Meter-A.E Con</label> 
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="foFlowMeterAeCon"
										ng-model="monthendreport.foFlowMeterAeCon"
										 maxlength="20">
								</div>
							</div>
							
							<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">Flow Meter- BLR</label> 
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="foFlowMeterBlr"
										ng-model="monthendreport.foFlowMeterBlr"
										 maxlength="20">
								</div>
							</div>	
									<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">Flow Meter- BLR Con</label> 
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="foFlowMeterBlrCon"
										ng-model="monthendreport.foFlowMeterBlrCon"
										 maxlength="20">
								</div>
							</div>	
									<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">Flow Meter- HFO Con</label> 
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="foHfoConsumed"
										ng-model="monthendreport.foHfoConsumed"
										 maxlength="20">
								</div>
							</div>	
							
											<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">Flow Meter- FL.MTR Con</label> 
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="flMtrCons"
										ng-model="monthendreport.flMtrCons"
										 maxlength="20">
								</div>
							</div>	
							 -->
											<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">LUCKOIL NAVIGO 6 SO - USED</label> 
								<div class="col-md-5">
									<input type="text" class="number-only form-control input-sm" name="loLukoilNavigo6soUsed" form-name="monthendreportform"
										ng-model="monthendreport.loLukoilNavigo6soUsed " validation="number"  ng-pattern-restrict="^[0-9.-]*$"
										 maxlength="20">
								</div>
							</div>	
							
									<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">LUCKOIL NAVIGO 6 SO -RCVD</label> 
								<div class="col-md-5">
									<input type="text" class="number-only form-control input-sm" name="loLukoilNavigo6soRcvd" form-name="monthendreportform"
										ng-model="monthendreport.loLukoilNavigo6soRcvd" validation="number"  ng-pattern-restrict="^[0-9.-]*$"
										 maxlength="20">
								</div>
							</div>	
							
									<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">LUCKOIL NAVIGO 6 SO - ROB</label> 
								<div class="col-md-5">
									<input type="text" class="number-only form-control input-sm" name="loLukoilNavigo6soRob" form-name="monthendreportform"
										ng-model="monthendreport.loLukoilNavigo6soRob" validation="number" ng-pattern-restrict="^[0-9.-]*$"
										 maxlength="20">
								</div>
							</div>	
							
									<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">LUCKOIL NAVIGO 6 SO - RATE</label> 
								<div class="col-md-5">
									<input type="text" class="number-only form-control input-sm" name="loLukoilNavigo6soRate" form-name="monthendreportform"
										ng-model="monthendreport.loLukoilNavigo6soRate| number : 2" disabled="disabled" ng-pattern-restrict="^[0-9.-]*$"
										 maxlength="20">
								</div>
							</div>
								<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">LUCKOIL NAVIGO 70-MCL - USED	</label> 
								<div class="col-md-5">
									<input type="text" class="number-only form-control input-sm" name="loLukoilNavigo70MclUsed" form-name="monthendreportform"
										ng-model="monthendreport.loLukoilNavigo70MclUsed" validation="number" ng-pattern-restrict="^[0-9.-]*$"
										 maxlength="20">
								</div>
							</div>
								
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
						
								<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">LUCKOIL NAVIGO 70-MCL - RCVD	</label> 
								<div class="col-md-5">
									<input type="text" class="number-only form-control input-sm" name="loLukoilNavigo70MclRcvd" form-name="monthendreportform"
										ng-model="monthendreport.loLukoilNavigo70MclRcvd" validation="number" ng-pattern-restrict="^[0-9.-]*$"
										 maxlength="20">
								</div>
							</div>
								<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">LUCKOIL NAVIGO 70-MCL - ROB	</label> 
								<div class="col-md-5">
									<input type="text" class="number-only form-control input-sm" name="loLukoilNavigo70MclRob" form-name="monthendreportform"
										ng-model="monthendreport.loLukoilNavigo70MclRob" ng-pattern-restrict="^[0-9.-]*$"
										 maxlength="20">
								</div>
							</div>
										<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">LUCKOIL NAVIGO 70-MCL - RATE	</label> 
								<div class="col-md-5">
									<input type="text" class="number-only form-control input-sm" name="loLukoilNavigo70MclRate"
										ng-model="monthendreport.loLukoilNavigo70MclRate| number : 2" disabled="disabled" ng-pattern-restrict="^[0-9.-]*$"
										 maxlength="20">
								</div>
							</div>
							
							<!-- 	<div class="form-group" ng-if="templateId == 'monthEndReportTemp2Id'">
								<label class="control-label col-md-6 col-lg-6">LUCKOIL NAVIGO 100-MCL - USED	</label> 
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="loLukoilNavigo100MclUsed"
										ng-model="monthendreport.loLukoilNavigo100MclUsed"
										 maxlength="20">
								</div>
							</div>
								<div class="form-group" ng-if="templateId == 'monthEndReportTemp2Id'">
								<label class="control-label col-md-6 col-lg-6">LUCKOIL NAVIGO 100-MCL - RCVD	</label> 
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="loLukoilNavigo100MclRcvd"
										ng-model="monthendreport.loLukoilNavigo100MclRcvd"
										 maxlength="20">
								</div>
							</div>
								<div class="form-group" ng-if="templateId == 'monthEndReportTemp2Id'">
								<label class="control-label col-md-6 col-lg-6">LUCKOIL NAVIGO 100-MCL - ROB	</label> 
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="loLukoilNavigo100MclRob"
										ng-model="monthendreport.loLukoilNavigo100MclRob"
										 maxlength="20">
								</div>
							</div>
										<div class="form-group" ng-if="templateId == 'monthEndReportTemp2Id'">
								<label class="control-label col-md-6 col-lg-6">LUCKOIL NAVIGO 100-MCL - RATE	</label> 
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="loLukoilNavigo100MclRate"
										ng-model="monthendreport.loLukoilNavigo100MclRate"
										 maxlength="20">
								</div>
							</div> -->
							
							
						<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">NAVIGO TPEO 30/30 - USED	</label> 
								<div class="col-md-5">
									<input type="text" class="number-only form-control input-sm" name="loNavigoTpeo3030Used" form-name="monthendreportform"
										ng-model="monthendreport.loNavigoTpeo3030Used" validation="number" ng-pattern-restrict="^[0-9.-]*$"
										 maxlength="20">
								</div>
							</div>
							<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">NAVIGO TPEO 30/30 - RCVD	</label> 
								<div class="col-md-5">
									<input type="text" class="number-only form-control input-sm" name="loNavigoTpeo3030Rcvd" form-name="monthendreportform"
										ng-model="monthendreport.loNavigoTpeo3030Rcvd" ng-pattern-restrict="^[0-9.-]*$"
										 maxlength="20">
								</div>
							</div>
							
							<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">NAVIGO TPEO 30/30 - ROB	</label> 
								<div class="col-md-5">
									<input type="text" class="number-only form-control input-sm" name="loNavigoTpeo3030Rob" ng-pattern-restrict="^[0-9.-]*$"
										ng-model="monthendreport.loNavigoTpeo3030Rob" validation="number" form-name="monthendreportform" 
										 maxlength="20">
								</div>
							</div>
							
							<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">NAVIGO TPEO 30/30 - RATE	</label> 
								<div class="col-md-5">
									<input type="text" class="number-only form-control input-sm" name="loNavigoTpeo3030Rate" 
										ng-model="monthendreport.loNavigoTpeo3030Rate| number : 2" disabled="disabled" ng-pattern-restrict="^[0-9.-]*$"
										 maxlength="20">
								</div>
							</div>
							
							
									<!-- <div class="form-group" ng-if="templateId == 'monthEndReportTemp2Id' || templateId == 'monthEndReportTemp4Id'">
									<label class="control-label col-md-6 col-lg-6">NAVIGO TPEO 40/40 - USED	</label> 
									<div class="col-md-5">
										<input type="text" class="form-control input-sm" name="loNavigoTpeo4040Used"
											ng-model="monthendreport.loNavigoTpeo4040Used"
											 maxlength="20">
									</div>
								</div>
								
								
								<div class="form-group" ng-if="templateId == 'monthEndReportTemp2Id' || templateId == 'monthEndReportTemp4Id'">
									<label class="control-label col-md-6 col-lg-6">NAVIGO TPEO 40/40 - RCVD	</label> 
									<div class="col-md-5">
										<input type="text" class="form-control input-sm" name="loNavigoTpeo4040Rcvd"
											ng-model="monthendreport.loNavigoTpeo4040Rcvd"
											 maxlength="20">
									</div>
								</div>
								
								<div class="form-group" ng-if="templateId == 'monthEndReportTemp2Id' || templateId == 'monthEndReportTemp4Id'" >
									<label class="control-label col-md-6 col-lg-6">NAVIGO TPEO 40/40 - ROB	</label> 
									<div class="col-md-5">
										<input type="text" class="form-control input-sm" name="loNavigoTpeo4040Rob"
											ng-model="monthendreport.loNavigoTpeo4040Rob"
											 maxlength="20">
									</div>
								</div>
								
								<div class="form-group" ng-if="templateId == 'monthEndReportTemp2Id' || templateId == 'monthEndReportTemp4Id'">
									<label class="control-label col-md-6 col-lg-6">NAVIGO TPEO 40/40 - RATE	</label> 
									<div class="col-md-5">
										<input type="text" class="form-control input-sm" name="loNavigoTpeo4040Rate"
											ng-model="monthendreport.loNavigoTpeo4040Rate"
											 maxlength="20">
									</div>
								</div> -->
							<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6"> A/E R.HRS</label> 
								<div class="col-md-5">
									<input type="text" class="number-only form-control input-sm" name="aeRHours" 
										ng-model="monthendreport.aeRHours" validation="number" form-name="monthendreportform" ng-pattern-restrict="^[0-9.-]*$"
										 maxlength="20">
								</div>
							</div>
							
					<!-- 		<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6"> Ttl HRS</label> 
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="totalHrs"
										ng-model="monthendreport.totalHrs"
										 maxlength="20">
								</div>
							</div>
							
							<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">COOL TREAT NCLT - USED	</label> 
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="cheCoolTreatNcltUsed"
										ng-model="monthendreport.cheCoolTreatNcltUsed"
										 maxlength="20">
								</div>
							</div>
							
							<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">COOL TREAT NCLT - RCVD </label> 
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="cheCoolTreatNcltRcvd"
										ng-model="monthendreport.cheCoolTreatNcltRcvd"
										 maxlength="20">
								</div>
							</div>
							
							<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">COOL TREAT NCLT - ROB </label> 
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="cheCoolTreatNcltRob"
										ng-model="monthendreport.cheCoolTreatNcltRob"
										 maxlength="20">
								</div>
							</div>
							
							<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">BWT ONE SHOT - USED </label> 
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="cheBwtOneShotUsed"
										ng-model="monthendreport.cheBwtOneShotUsed"
										 maxlength="20">
								</div>
							</div>
							
							<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">BWT ONE SHOT - RCVD </label> 
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="cheBwtOneShotRcvd"
										ng-model="monthendreport.cheBwtOneShotRcvd"
										 maxlength="20">
								</div>
							</div>
							
							<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">BWT ONE SHOT - ROB </label> 
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="cheBwtOneShotRob"
										ng-model="monthendreport.cheBwtOneShotRob"
										 maxlength="20">
								</div>
							</div>
							
							<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">RADAR - X </label> 
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="radarX"
										ng-model="monthendreport.radarX"
										 maxlength="20">
								</div>
							</div>
							
							<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">RADAR - S </label> 
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="radarS"
										ng-model="monthendreport.radarS"
										 maxlength="20">
								</div>
							</div>
							
							<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6"> M.ENG SUMP LEVEL </label> 
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="mEngSumpLevel"
										ng-model="monthendreport.mEngSumpLevel"
										 maxlength="20">
								</div>
							</div>
							
							<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">FRSEH WATER - RCVD </label> 
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="freshWaterRcvd"
										ng-model="monthendreport.freshWaterRcvd"
										 maxlength="20">
								</div>
							</div>
							
							<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">FRSEH WATER - MADE </label> 
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="freshWaterMade"
										ng-model="monthendreport.freshWaterMade"
										 maxlength="20">
								</div>
							</div>
							
							
							<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">FRSEH WATER - USED </label> 
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="freshWaterUsed"
										ng-model="monthendreport.freshWaterUsed"
										 maxlength="20">
								</div>
							</div>
							
							<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">FRSEH WATER - DAILY </label> 
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="freshWaterDaily"
										ng-model="monthendreport.freshWaterDaily"
										 maxlength="20">
								</div>
							</div>
							
										<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">FRSEH WATER - ROB </label> 
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="freshWaterRob"
										ng-model="monthendreport.freshWaterRob"
										 maxlength="20">
								</div>
							</div> -->
						</fieldset>
					</div>
				</div>
				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<button ng-model="add" class="btn btn-success"
								ng-if="!isEdit"
								data-ng-click="savemonthendreport(monthendreport,temp,monthendreportform)"
								type="submit">
								<i class="fa fa-save"></i> Save
							</button>
							<button class="btn btn-success"
								ng-if="isEdit" id="update"
								data-ng-click="updatemonthendreport(monthendreport,temp,monthendreportform)"
								type="submit">
								<i class="fa fa-save"></i> Update
							</button>
							<button class="btn btn-danger" type="reset"
								class="btn btn-success" ng-click="cancel()">
								<i class="fa fa-close"></i> Cancel
							</button>
						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>