<div class="wrapper-md " ng-init="FetchContainerList();">
 <div class="panel panel-default panel-default-form">
  <%@include file="/views/layout/panel-header-form.jsp"%>
  <div class="panel-body">
   <section widget-grid id="widget-grid">
    <div class="row">
     <article class="col-sm-12">
      <div class="panel-body">
       <form class="form-horizontal" name="rateControlAddForm" novalidate>
        <div class="row">
         <div class="col-sm-12 col-md-4 col-lg-6">
          <fieldset>
           <div class="form-group">
            <label class="col-md-4 control-label">
             POL
             <span style="color: red;">*</span>
            </label>
            <div class="col-md-5">
             <selectivity list="polList" property="rateControlData.pol" id="pol"></selectivity>
            </div>
           </div>
           <div class="form-group">
            <label class="col-md-4 control-label">
             From Date
             <span style="color: red;">*</span>
            </label>
            <div class="col-md-5">
             <div class='input-group date datetimepick'>
              <input type="text" class="form-control" ng-model="rateControlData.fromdate" placeholder="dd/mm/yyyy" id="fromdate"
               value="{{rateControlData.fromdate}}" />
              <span class="input-group-addon">
               <span class="glyphicon glyphicon-calendar"> </span>
              </span>
             </div>
            </div>
           </div>
          </fieldset>
         </div>
         <div class="col-sm-12 col-md-4 col-lg-6">
          <fieldset>
           <div class="form-group">
            <label class="col-md-4 control-label">
             POD
             <span style="color: red;">*</span>
            </label>
            <div class="col-md-5">
             <selectivity list="podList" property="rateControlData.pod" id="pod"></selectivity>
            </div>
           </div>
           <div class="form-group">
            <label class="col-md-4 control-label">
             To Date
             <span style="color: red;">*</span>
            </label>
            <div class="col-md-5">
             <div class='input-group date datetimepick'>
              <input type="text" class="form-control" ng-model="rateControlData.todate" placeholder="dd/mm/yyyy" id="todate" value="{{rateControlData.todate}}" />
              <span class="input-group-addon">
               <span class="glyphicon glyphicon-calendar"> </span>
              </span>
             </div>
            </div>
           </div>
          </fieldset>
         </div>
        </div>
        <div class="row">
         <div class="col-sm-12 col-md-12 col-lg-12">
          <div class="content well">
           <div class="row padding-top-15">
            <div class="panel-body jarvis-content " st-table="displayedCollection" st-safe-src="containerTypeList">
             <div class="col-md-12">
              <table class="table table-bordered">
               <thead>
                <tr style="background-color: #eee;">
                 <th style="text-align: center;">Type</th>
                 <th style="text-align: left;">Floor Rate</th>
                 <th style="text-align: left;">Ceil Rate</th>
                 <th></th>
                </tr>
               </thead>
               <tbody ng-repeat="r in displayedCollection">
                <tr>
                 <td class="text-center">{{r.containertype}}</td>
                 <td class="col-md-3">
                  <input type="text" class="input-sm" name="floorrate" ng-model="r.floorrate" ng-pattern="/[0-9]+(\.[0-9][0-9]?)?/" placeholder="0.0" required>
                 </td>
                 <td class="col-md-4">
                  <input type="text" class="input-sm" name="ceilrate" ng-model="r.ceilrate" ng-pattern="/[0-9]+(\.[0-9][0-9]?)?/" placeholder="0.0" required>
                 </td>
                </tr>
               </tbody>
              </table>
             </div>
            </div>
           </div>
          </div>
         </div>
        </div>
        <div class="form-actions">
         <div class="row">
          <div class="col-md-12">
           <button class="btn btn-success" ng-if="!rateControlValidate.isEdit" type="submit"
            ng-click="save(rateControlAddForm,rateControlData,rateControlValidate)">
            <i class="fa fa-save"></i>
            Save
           </button>
           <button class="btn btn-success" ng-if="rateControlValidate.isEdit" type="submit"
            ng-click="save(rateControlAddForm,rateControlData,rateControlValidate)">
            <i class="fa fa-save"></i>
            Update
           </button>
           <button class="btn btn-danger" ng-click="cancel()" type="button">
            <i class="fa fa-close"></i>
            Cancel
           </button>
          </div>
         </div>
        </div>
       </form>
      </div>
     </article>
    </div>
   </section>
  </div>
 </div>
</div>