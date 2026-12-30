<style>
.equi-align {
	margin: 0 !important;
	line-height: 30px !important;
}

.b-1x {
	border: 1px solid #CEE3FC !important;
	border-right: 0px;
}

.br-0-x {
	border-right: 0px !important;
}

.bt-0-x {
	border-top: 0px !important;
}

.bbt-1-x {
	border-bottom: 1px solid #CEE3FC !important;
}
</style>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<form class="form-horizontal" name="OffHireForm">
				<div class="row padding-bottom-15">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<fieldset>
							<div class="row">
								<div class="form-group col-md-4">
									<label class="col-md-4 control-label">Vessel Name</label>
									<div class="col-md-5">
										<label class="control-label">{{OffHire.vesselName}}</label>
									</div>
								</div>
								<div class="form-group col-md-4">
									<label class="col-md-4 control-label">Voyage</label>
									<div class="col-md-5">
										<label class="control-label">{{OffHire.voyageId}}</label>
									</div>
								</div>
								<div class="form-group col-md-4">
									<label class="control-label col-md-4">Service</label>
									<div class="col-md-5">
										<label class="control-label">{{OffHire.sectorName}}</label>
									</div>
								</div>
							</div>
							<div class="row">
								<div class="form-group col-md-4">
									<label class="col-md-4 control-label">Port Of Call </label>
									<div class="col-md-5">
										<label class="control-label">{{OffHire.portId}}</label>
									</div>
								</div>
								<div class="form-group col-md-4">
									<label class="col-md-4 control-label">Steaming(From)</label>
									<div class="col-md-5">
										<label class="control-label">{{OffHire.fromPort}}</label>
									</div>
								</div>
								<div class="form-group col-md-4">
									<label class="col-md-4 control-label">Steaming(To)</label>
									<div class="col-md-5">
										<label class="control-label">{{OffHire.toPort}}</label>
									</div>
								</div>
								<div class="form-group col-md-4">
									<label class="col-md-4 control-label">Speed Up Bunker
										Claim</label>
									<div class="col-md-5">
										<label class="control-label">{{OffHire.bunkerClaim}}</label>
									</div>
								</div>
								<div class="form-group col-md-4">
									<label class="col-md-4 control-label">MGO  / VLSFO ADDL. Consumption Claim</label>
									<div class="col-md-5">
										<label class="control-label">{{OffHire.bunkerMgoVlsfoClaim}}</label>
									</div>
								</div>
							</div>

							<div class="row">
								<div class="form-group col-md-4">

									<div class="form-group">
										<label class="col-md-4 control-label"> Vessel Returned
											To Owner/Service Change </label>
										<div class="col-md-8 line-height-30">
											<div class="radio radio-inline">
												<label class="i-checks"> <input type="radio"
													class="radiobox style-0" disabled
													ng_model="OffHire.vesselreturned" value="Y"> <i></i>
													YES
												</label>
											</div>
											<div class="radio radio-inline">
												<label class="i-checks"> <input type="radio"
													class="radiobox style-0" disabled
													ng_model="OffHire.vesselreturned" value="N"> <i></i>
													NO
												</label>
											</div>
										</div>
									</div>
								</div>
							</div>
						</fieldset>
					</div>
				</div>

				<div class="row padding-top-15 width_97 m-n-auto">
					<div
						class="col-sm-12 col-md-12 col-lg-6 padding-left-10 b-1x br-0-x">
						<fieldset>
							<div class="form-group bbt-1-x">
								<label class="col-md-4 control-label">Off Hire (From)</label>
								<div class="col-md-8">
									<label class="control-label ">{{OffHire.offHireFrom}}</label>
								</div>
							</div>
							<div class="form-group bbt-1-x">
								<label class="control-label col-md-4">Off Hire (To)</label>
								<div class="col-md-8">
									<label class="control-label ">{{OffHire.offHireTo}}</label>
								</div>
							</div>
							<div class="form-group bbt-1-x">
								<label class="col-md-4 control-label">Total Off Hire
									Time</label>
								<div class="col-md-8">
									<label class="control-label ">{{OffHire.totalOffHire}}</label>
								</div>
							</div>

							<div class="form-group bbt-1-x">
								<label class="col-md-4 control-label">Charter Hire Rate</label>
								<div class="col-md-5">
									<label class="control-label">{{OffHire.charterHireRate}}</label>
								</div>
							</div>


							<div class="form-group bbt-1-x">
								<label class="col-md-4 control-label">Off Hire Amount</label>
								<div class="col-md-5">
									<label class="control-label">{{OffHire.offHireAmnt}}</label>
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-4 control-label"
									style="padding-bottom: 10px;">Total Off Hire Amount</label>
								<div class="col-md-5">
									<label class="control-label">{{
									(OffHire.totalOffHireAmnt*1) + ( (((OffHire.bunkerRecordFromFo*1 + OffHire.bunkerOffHireFromFo*1)-(OffHire.bunkerOnHireFromFo*1))*1 * (OffHire.bunkerOnHireFromFoRate*1)*1)*1 +
										(((OffHire.bunkerRecordFromDo*1 + OffHire.bunkerOffHireFromDo*1)-(OffHire.bunkerOnHireFromDo*1))*1 * (OffHire.bunkerOnHireFromDoRate*1)*1)*1 + 
										(((OffHire.bunkerRecordFromVlsfo*1 + OffHire.bunkerOffHireFromVlsfo*1)-(OffHire.bunkerOnHireFromVlsfo*1))*1 * (OffHire.bunkerOnHireFromVlsfoRate*1)*1)*1 +
										(((OffHire.bunkerRecordFromLsmgo*1 + OffHire.bunkerOffHireFromLsmgo*1)-(OffHire.bunkerOnHireFromLsmgo*1))*1 * (OffHire.bunkerOnHireFromLsmgoRate*1)*1)*1) + (OffHire.bunkerClaim*1)  
									|number:2}}</label>
								</div>
							</div>
							<!--{{((OffHire.bunkerRecordFromFo*1 + OffHire.bunkerOffHireFromFo*1)-(OffHire.bunkerOnHireFromFo*1) | number:2)*1 * (OffHire.bunkerOnHireFromFoRate*1)}} {{((OffHire.bunkerRecordFromDo*1 + OffHire.bunkerOffHireFromDo*1)-(OffHire.bunkerOnHireFromDo*1) | number:2)*1 * (OffHire.bunkerOnHireFromDoRate*1)}} -->
							<!--  <div class="form-group">
        <label class="col-md-4 control-label"></label>
        <div class="col-md-5">
      		<label class="control-label"></label>
        </div>
       </div>
       
       <div class="form-group">
        <label class="col-md-4 control-label"></label>
        <div class="col-md-5">
      		<label class="control-label"></label>
        </div>
       </div> -->

						</fieldset>
					</div>

					<div class="col-sm-12 col-md-12 col-lg-6 padding-right-10 b-1x ">
					<fieldset>
							<div class="form-group bbt-1-x">
								<table border=1 width=890 cellspacing=2 cellpadding=10
									style="border-color: #e0edfd;">
									<tr>
										<td style="width: 175px;text-align: center;">
											<p></p>
										</td>
										<td  style="text-align: center;">
											<p>FO(HS)</p>
										</td>
										<td style="text-align: center;">
											<p>FO(HS) Rate</p>
										</td>
											<td style="text-align: center;">
											<p>GO(HS)</p>
										</td>
										<td style="text-align: center;">
											<p>GO(HS) Rate</p>
										</td>
										<td style="text-align: center;">
											<p>FO(LS)</p>
										</td>
										<td style="text-align: center;">
											<p>FO(LS) Rate</p>
										</td>
										<td style="text-align: center;">
											<p>GO(LS)</p>
										</td>
										<td style="text-align: center;">
											<p>GO(LS) Rate</p>
										</td>
									</tr>
									<tr>
									<td style="width: 175px;text-align: center;">
											<p >Bunkers (Upon offhire)</p>
										</td>
										<td style="text-align: center;">
											<p>{{OffHire.bunkerOffHireFromFo}}</p>
										</td>
										<td style="text-align: center;">
											<p>{{OffHire.bunkerOffHireFromFoRate}}</p>
										</td>
										<td style="text-align: center;">
											<p>{{OffHire.bunkerOffHireFromDo}}</p>
										</td>
										<td style="text-align: center;">
											<p>{{OffHire.bunkerOffHireFromDoRate}}</p>
										</td>
										
										<td style="text-align: center;">
											<p>{{OffHire.bunkerOffHireFromVlsfo}}</p>
										</td>
										<td style="text-align: center;">
											<p>{{OffHire.bunkerOffHireFromVlsfoRate}}</p>
										</td>
										<td style="text-align: center;">
											<p>{{OffHire.bunkerOffHireFromLsmgo}}</p>
										</td>
										<td style="text-align: center;">
											<p>{{OffHire.bunkerOffHireFromLsmgoRate}}</p>
										</td>
									</tr>
									<tr>
									<td style="width: 175px;text-align: center;">
											<p >Bunkers Recd (Upon offhire)</p>
										</td>
										<td style="text-align: center;">
											<p>{{OffHire.bunkerRecordFromFo}}</p>
										</td>
										<td style="text-align: center;">
											<p>{{OffHire.bunkerRecordFromFoRate}}</p>
										</td>
										<td style="text-align: center;">
											<p>{{OffHire.bunkerRecordFromDo}}</p>
										</td>
										<td style="text-align: center;">
											<p>{{OffHire.bunkerRecordFromDoRate}}</p>
										</td>
										
										<td style="text-align: center;">
											<p>{{OffHire.bunkerRecordFromVlsfo}}</p>
										</td>
										<td style="text-align: center;">
											<p>{{OffHire.bunkerRecordFromVlsfoRate}}</p>
										</td>
										<td style="text-align: center;">
											<p>{{OffHire.bunkerRecordFromLsmgo}}</p>
										</td>
										<td style="text-align: center;">
											<p>{{OffHire.bunkerRecordFromLsmgoRate}}</p>
										</td>
									</tr>
									
									<tr>
									<td style="width: 175px;text-align: center;">
											<p >Bunkers (Upon onhire)</p>
										</td>
										<td style="text-align: center;">
											<p>{{OffHire.bunkerOnHireFromFo}}</p>
										</td>
										<td style="text-align: center;">
											<p>{{OffHire.bunkerOnHireFromFoRate}}</p>
										</td>
										<td style="text-align: center;">
											<p>{{OffHire.bunkerOnHireFromDo}}</p>
										</td>
										<td style="text-align: center;">
											<p>{{OffHire.bunkerOnHireFromDoRate}}</p>
										</td>
										
										<td style="text-align: center;">
											<p>{{OffHire.bunkerOnHireFromVlsfo}}</p>
										</td>
										<td style="text-align: center;">
											<p>{{OffHire.bunkerOnHireFromVlsfoRate}}</p>
										</td>
										<td style="text-align: center;">
											<p>{{OffHire.bunkerOnHireFromLsmgo}}</p>
										</td>
										<td style="text-align: center;">
											<p>{{OffHire.bunkerOnHireFromLsmgoRate}}</p>
										</td>
									</tr>
									
									<tr>
									<td style="width: 175px;text-align: center;">
											<p >Total Bunker Consumption</p>
										</td>
										<td style="text-align: center;">
											<p>{{(((OffHire.bunkerRecordFromFo*1) + (OffHire.bunkerOffHireFromFo*1)) - (OffHire.bunkerOnHireFromFo*1))*1 | number:2}}</p>
										</td>
										<td style="text-align: center;">
											<p> </p>
										</td>
										<td style="text-align: center;">
											<p>{{((OffHire.bunkerRecordFromDo*1+OffHire.bunkerOffHireFromDo*1)-(OffHire.bunkerOnHireFromDo*1))*1 | number:2}}</p>
										</td>
										<td style="text-align: center;">
											<p> </p>
										</td>
										
										<td style="text-align: center;">
											<p>{{(((OffHire.bunkerRecordFromVlsfo*1) + (OffHire.bunkerOffHireFromVlsfo*1)) - (OffHire.bunkerOnHireFromVlsfo*1))*1 | number:2}}</p>
										</td>
										<td style="text-align: center;">
											<p> </p>
										</td>
										<td style="text-align: center;">
											<p>{{(((OffHire.bunkerRecordFromLsmgo*1) + (OffHire.bunkerOffHireFromLsmgo*1)) - (OffHire.bunkerOnHireFromLsmgo*1))*1 | number:2}}</p>
										</td>
										<td style="text-align: center;">
											<p></p>
										</td>
									</tr>
									
									<tr>
									<td style="width: 175px;text-align: center;">
											<p >Bunker Rate</p>
										</td>
										<td style="text-align: center;">
											<p></p>
										</td>
										<td style="text-align: center;">
											<p>{{OffHire.bunkerOnHireFromFoRate}} </p>
										</td>
										<td style="text-align: center;">
											<p> </p>
										</td>
										<td style="text-align: center;">
											<p>{{OffHire.bunkerOnHireFromDoRate}} </p>
										</td>
										
										<td style="text-align: center;">
											<p> </p>
										</td>
										<td style="text-align: center;">
											<p> {{OffHire.bunkerOnHireFromVlsfoRate}}</p>
										</td>
										<td style="text-align: center;">
											<p> </p>
										</td>
										<td style="text-align: center;">
											<p>{{OffHire.bunkerOnHireFromLsmgoRate}}</p>
										</td>
									</tr>
									
									<tr>
									<td style="width: 175px;text-align: center;">
											<p >Bunker Consumption Amount</p>
										</td>
										<td style="text-align: center;">
											<p>{{(((OffHire.bunkerRecordFromFo*1 + OffHire.bunkerOffHireFromFo*1)-(OffHire.bunkerOnHireFromFo*1) | number:2)*1 * (OffHire.bunkerOnHireFromFoRate*1)*1) | number:2}}</p>
										</td>
										<td style="text-align: center;">
											<p> </p>
										</td>
										<td style="text-align: center;">
											<p>{{(((OffHire.bunkerRecordFromDo*1 + OffHire.bunkerOffHireFromDo*1)-(OffHire.bunkerOnHireFromDo*1) | number:2)*1 * (OffHire.bunkerOnHireFromDoRate*1)*1) | number:2}}</p>
										</td>
										<td style="text-align: center;">
											<p> </p>
										</td>
										
										<td style="text-align: center;">
											<p> {{(((OffHire.bunkerRecordFromVlsfo*1 + OffHire.bunkerOffHireFromVlsfo*1)-(OffHire.bunkerOnHireFromVlsfo*1) | number:2)*1 * (OffHire.bunkerOnHireFromVlsfoRate*1)*1) | number:2}}</p>
										</td>
										<td style="text-align: center;">
											<p>  </p>
										</td>
										<td style="text-align: center;">
											<p>{{(((OffHire.bunkerRecordFromLsmgo*1 + OffHire.bunkerOffHireFromLsmgo*1)-(OffHire.bunkerOnHireFromLsmgo*1) | number:2)*1 * (OffHire.bunkerOnHireFromLsmgoRate*1)*1) | number:2}} </p>
										</td>
										<td style="text-align: center;">
											<p></p>
										</td>
									</tr>
									 
								</table>
							</div>
							</fieldset>
						<!-- <fieldset>
							<div class="form-group bbt-1-x">
							
								<label class="col-md-4 control-label"></label>
								<div class="col-md-8">
									<div class="col-md-3 nopadding">
										<label class="control-label col-md-4">FO</label>
										<div class="col-md-7 nopadding">
											<label class="control-label col-md-4">DO</label>
										</div>
									</div>
									<div class="col-md-3 nopadding">
										<label class="control-label col-md-4">DO</label>
										<div class="col-md-7 nopadding">
											<label class="control-label col-md-4">DO</label>
										</div>
									</div>
									<div class="col-md-3 nopadding">
										<label class="control-label col-md-4">DO</label>
										<div class="col-md-7 nopadding">
											<label class="control-label col-md-4">FO RATE</label>
										</div>
									</div>
									<div class="col-md-3 nopadding">
										<label class="control-label col-md-4">DO</label>
										<div class="col-md-7 nopadding">
											<label class="control-label col-md-4">DO RATE</label>
										</div>
									</div>
								</div>
							</div>
							<div class="form-group bbt-1-x">
								<label class="col-md-4 control-label">Bunkers (Upon
									offhire)</label>
								<div class="col-md-8">
									<div class="col-md-3 nopadding">
										<label class="control-label col-md-4">{{OffHire.bunkerOffHireFromFo}}</label>
										<div class="col-md-7 nopadding">
											<label class="control-label col-md-4"></label>
										</div>
									</div>
									<div class="col-md-3 nopadding">
										<label class="control-label col-md-4">DO</label>
										<div class="col-md-7 nopadding">
											<label class="control-label col-md-4">{{OffHire.bunkerOffHireFromDo}}</label>
										</div>
									</div>
									<div class="col-md-3 nopadding">
										<label class="control-label col-md-4">{{OffHire.bunkerOffHireFromFoRate}}</label>
										<div class="col-md-7 nopadding">
											<label class="control-label col-md-4"></label>
										</div>
									</div>
									<div class="col-md-3 nopadding">
										<label class="control-label col-md-4">DO</label>
										<div class="col-md-7 nopadding">
											<label class="control-label col-md-4">{{OffHire.bunkerOffHireFromDoRate}}</label>
										</div>
									</div>

								</div>
							</div>
							<div class="form-group bbt-1-x">
								<label class="col-md-4 control-label">Bunkers Recd (Upon
									offhire)</label>
								<div class="col-md-8">
									<div class="col-md-3 nopadding">
										<label class="control-label col-md-4">{{OffHire.bunkerRecordFromFo}}</label>
										<div class="col-md-7 nopadding">
											<label class="control-label col-md-4"></label>
										</div>
									</div>
									<div class="col-md-3 nopadding">
										<label class="control-label col-md-4">{{OffHire.bunkerRecordFromDo}}</label>
										<div class="col-md-7 nopadding">
											<label class="control-label col-md-4"></label>
										</div>
									</div>
									<div class="col-md-3 nopadding">
										<label class="control-label col-md-4">{{OffHire.bunkerRecordFromFoRate}}</label>
										<div class="col-md-7 nopadding">
											<label class="control-label col-md-4"></label>
										</div>
									</div>
									<div class="col-md-3 nopadding">
										<label class="control-label col-md-4">DO</label>
										<div class="col-md-7 nopadding">
											<label class="control-label col-md-4">{{OffHire.bunkerRecordFromDoRate}}</label>
										</div>
									</div>
								</div>
							</div>

							<div class="form-group bbt-1-x" >
								<label class="col-md-4 control-label">Bunkers (Upon
									onhire)</label>
								<div class="col-md-8">
									<div class="col-md-3 nopadding">
										<label class="control-label col-md-4">{{OffHire.bunkerOnHireFromFo}}</label>
										<div class="col-md-7 nopadding">
											<label class="control-label col-md-4"></label>
										</div>
									</div>
									<div class="col-md-3 nopadding">
										<label class="control-label col-md-4">{{OffHire.bunkerOnHireFromDo}}</label>
										<div class="col-md-7 nopadding">
											<label class="control-label col-md-4"></label>
										</div>
									</div>
									<div class="col-md-3 nopadding">
										<label class="control-label col-md-4">{{OffHire.bunkerOnHireFromFoRate}}</label>
										<div class="col-md-7 nopadding">
											<label class="control-label col-md-4"></label>
										</div>
									</div>
									<div class="col-md-3 nopadding">
										<label class="control-label col-md-4">DO</label>
										<div class="col-md-7 nopadding">
											<label class="control-label col-md-4">{{OffHire.bunkerOnHireFromDoRate}}</label>
										</div>
									</div>
								</div>
							</div>

							<div class="form-group bbt-1-x">
								<label class="col-md-4 control-label">Total Bunker
									Consumption</label>
								<div class="col-md-8">
									<div class="col-md-3 nopadding">
										 <label class="control-label col-md-4">{{OffHire.totalConsumptionFo}}</label>
										<label class="control-label col-md-4">{{(((OffHire.bunkerRecordFromFo*1) + (OffHire.bunkerOffHireFromFo*1)) - (OffHire.bunkerOnHireFromFo*1))*1 | number:2}}</label>
										<div class="col-md-7 nopadding">
											<label class="control-label col-md-4"></label>
										</div>
									</div>
									<div class="col-md-3 nopadding">
										 <label class="control-label col-md-4">{{OffHire.totalConsumptionDo}}</label>
										<label class="control-label col-md-4">{{((OffHire.bunkerRecordFromDo*1+OffHire.bunkerOffHireFromDo*1)-(OffHire.bunkerOnHireFromDo*1))*1 | number:2}}</label>
										<div class="col-md-7 nopadding">
											<label class="control-label col-md-4"></label>
										</div>
									</div>
								</div>
							</div>

							<div class="form-group bbt-1-x">
								<label class="col-md-4 control-label">Bunker Rate</label>
								<div class="col-md-8">
									<div class="col-md-3 nopadding">
										<label class="control-label col-md-4">{{OffHire.bunkerOnHireFromFoRate}}</label>
										<div class="col-md-7 nopadding">
											<label class="control-label col-md-4"></label>
										</div>
									</div>
									<div class="col-md-3 nopadding">
										<label class="control-label col-md-4">DO</label>
										<div class="col-md-7 nopadding">
											<label class="control-label col-md-4">{{OffHire.bunkerOnHireFromDoRate}}</label>
										</div>
									</div>
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-4 control-label">Bunker Consumption
									Amount</label>
								<div class="col-md-8">

									<div class="col-md-3 nopadding">
										<label class="control-label col-md-4">{{(((OffHire.bunkerRecordFromFo*1 +
											OffHire.bunkerOffHireFromFo*1)-(OffHire.bunkerOnHireFromFo*1)
											| number:2)*1 * (OffHire.bunkerOnHireFromFoRate*1)*1) |
											number:2}} </label>
										<div class="col-md-7 nopadding">
											<label class="control-label col-md-4"></label>
										</div>
									</div>
									<div class="col-md-3 nopadding">
										<label class="control-label col-md-4">{{(((OffHire.bunkerRecordFromDo*1
											+
											OffHire.bunkerOffHireFromDo*1)-(OffHire.bunkerOnHireFromDo*1)
											| number:2)*1 * (OffHire.bunkerOnHireFromDoRate*1)*1) |
											number:2}} </label>
										<div class="col-md-7 nopadding">
											<label class="control-label col-md-4"></label>
										</div>
									</div>
								</div>
							</div>
						</fieldset> -->
					</div>
					<div class="col-sm-12 col-md-12 col-lg-12 b-1x bt-0-x">
						<div class="form-group">
							<label class="col-md-2 control-label">Reasons for Off
								Hire</label>
							<div class="col-md-10">
								<label class="control-label" style="text-align: justify;">{{OffHire.reasonOffHire}}</label>
							</div>
						</div>
					</div>
				</div>

				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<button class="btn btn-success" type="reset"
								ng-click="loadList()">
								<i class="fa fa-arrow-left"></i> Back to List
							</button>
						</div>
					</div>
				</div>

			</form>
		</div>

	</div>
</div>
