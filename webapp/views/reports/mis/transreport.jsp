<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb inline-block padding-left-10">
				<li><a>Operations</a></li>
				<li><a>Transhipment</a></li>
				<li><a>T/S Report</a></li>
			</ol>
		</div>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
			<form name="tsreportForm" class="form-horizontal" novalidate>
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<!--   <div class="form-group ">
        <label class="col-md-5 control-label">POT</label>
        <div class="col-md-7">
         <selectivity list="portList" property="translo.pot" id="pot_id" ng-model="translo.pot" name="pot_id" validation="required" friendly-name="PORT"
          form-name="tscondetaForm"></selectivity>
        </div>
       </div> -->
							<div class="form-group ">
								<label class="col-md-5 control-label">Origin Port</label>
								<div class="col-md-7">
									<selectivity list="portList" property="translo.orginport"
										id="orginport_id" ng-model="translo.orginport"
										name="orginport_id" validation="required" friendly-name="PORT"
										form-name="tscondetaForm"></selectivity>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label">Customer</label>
								<div class="col-md-7">
									<selectivity list="mloList" property="translo.mlo" id="mlo_id"
										ng-model="translo.mlo" name="mlo_id"></selectivity>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label">DIS-ROTATION</label>
								<div class="col-md-7">
									<input type="text" class="form-control input-sm"
										name="disRotation_id" id="disRotation_id"
										ng-model="translo.disRotation" />
								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>

							<div class="form-group ">
								<label class="col-md-5 control-label">FROM DT</label>
								<div class="col-md-7 ">
									<div class="input-group input-append date" id="fromdateDate">
										<input type="text" class="form-control input-sm"
											name="fromdate" id="fromdate" ng-model="translo.fromdate"
											placeholder='dd/mm/yyyy' friendly-name="FROM DATE"
											validation="date_euro_long" /> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label">DIS-VOYAGE</label>
								<div class="col-md-7">
									<input type="text" class="form-control input-sm"
										name="disVoyage_id" id="disVoyage_id"
										ng-model="translo.disVoyage" />
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label">LOAD-ROTATION</label>
								<div class="col-md-7">
									<input type="text" class="form-control input-sm"
										name="loadRotation_id" id="loadRotation_id"
										ng-model="translo.loadRotation" />
								</div>
							</div>
						</fieldset>
					</div>

					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<!--      <div class="form-group">
        <label class="col-md-5 control-label">Sector</label>
        <div class="col-md-7">
         <selectivity list="serviceList" property="translo.service" id="service_id" ng-model="translo.service" name="service_id"></selectivity>
        </div>
       </div> -->
							<div class="form-group ">
								<label class="col-md-5 control-label">TO DT</label>
								<div class="col-md-7 ">
									<div class="input-group input-append date" id="todateDate">
										<input type="text" class="form-control input-sm" name="todate"
											id="todate" ng-model="translo.todate"
											placeholder='dd/mm/yyyy' friendly-name="TO DATE"
											validation="date_euro_long" /> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label">LOAD-VOYAGE</label>
								<div class="col-md-7">
									<input type="text" class="form-control input-sm"
										name="loadVoyage_id" id="loadVoyage_id"
										ng-model="translo.loadVoyage" />
								</div>
							</div>
						</fieldset>
					</div>
				</div>

				<!--     <div ng-if="messageHeaderList.length > 0">
     <div>
      <header id="btntoggle" data-role="heading" class="btn btn-default col-sm-12 col-md-12 col-lg-12" data-ng-click="isCollapsed = !isCollapsed">
       <div class="row">
        <a>Report Header</a>
       </div>
      </header>
      <div data-role="content" class="form-horizontal" data-collapse="isCollapsed">
       <ul class="dragList row list-unstyled">
        <li data-ng-repeat="column in messageHeaderList" class="col-sm-3 col-md-3 col-lg-3">
         <div class="row" data-ng-drag="column.isDraggable" data-ng-drop="column.isDraggable" data-ng-drop-success="onDropComplete($index, $data,$event)"
          data-ng-drag-data="column" style="width: 100%">
          <label class="control-label col-md-8">{{column.title}} :</label>
          <div class="col-md-4">
           <label class="i-checks m-b-none checkbox">
            <input type="checkbox" data-ng-click="getSelectedColumn(column)" data-ng-model="column.visible" data-ng-disabled="column.isDefault" />
            <i></i>
           </label>
          </div>
         </div>
        </li>
        <li class="col-md-3 col-sm-3 col-lg-3 last-child" data-ng-drop="true" data-ng-drop-success="onDropComplete($index, $data,$event)">
         <div class="row">
          <div class="col-md-4">
           <label class="i-checks m-b-none checkbox"> </label>
          </div>
         </div>
        </li>
       </ul>
      </div>
     </div>
    </div> -->
				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<div class="content">
							<div class="form-actions">
								<div class="row">
									<div class="col-md-12">
										<!--    <button class="btn btn-success" type="button" ng-click="getData()">
           <i class="fa fa-save"></i>
           Submit
          </button> -->
										<button class="btn btn-info" type="button" ng-click="reset()">
											<i class="fa fa-close"></i> Reset
										</button>
										<button class="btn btn-primary"
											data-ng-click="excel(tsreportForm);" type="button">
											<i class="fa fa-print"></i> Export Excel
										</button>
										<div class="excel"></div>

									</div>
								</div>
							</div>
						</div>
					</div>
				</div>
			</form>
		</div>
		<%--  <div class="panel-body " st-table="displayedCollection" st-safe-src="rowCollection">
   <div class="table-responsive ">
    <table class="table table-striped b-t b-light table-hover dataTable no-footer">
     <thead class="dataTables-Main-Head">
      <tr>
       <th class="width_7 text-center" data-ng-repeat="column in messageHeaderList " st-sort="{{column.id}}" data-ng-class={hide:(!column.visible)} rowspan={{column.rowspan}}
        colspan={{column.colspan}}>{{column.title}}</th>
      </tr>
      
     </thead>
     <tbody ng-repeat="objTranslationItem in displayedCollection" ng-if="displayedCollection.length>0">
      <tr>
       <td ng-repeat="column in messageHeaderList"    data-ng-class={hide:(!column.visible)}> {{objTranslationItem[column.id]}}
        <table style="width: 100%">
          
        </table>
       </td>
      </tr>
     </tbody>
    </table>
   </div>
   <footer class="panel-footer">
    <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
   </footer>
  </div>
   --%>
	</div>
</div>