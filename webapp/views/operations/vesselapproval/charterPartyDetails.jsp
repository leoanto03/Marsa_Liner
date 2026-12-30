<div class="panel-body">
    <form class="form-horizontal" name="charterPartyForm">
        <div class="row">
            <fieldset>
                <legend>Vessel Performance & Capacity</legend>
                
                <!-- ROW 1 -->
                <div class="col-md-4">
                    <div class="form-group">
                        <label class="col-md-5 control-label">Service Speed</label>
                        <div class="col-md-7">
                            <input type="text" class="form-control" 
                                   ng-model="vesselMasterBean.serviceSpeed" 
                                   placeholder="e.g. 14 Knots">
                        </div>
                    </div>
                </div>

                <div class="col-md-4">
                    <div class="form-group">
                        <label class="col-md-5 control-label">Max Bunker Capacity</label>
                        <div class="col-md-7">
                            <input type="text" class="form-control" 
                                   ng-model="vesselMasterBean.maxBunkerCapacity" 
                                   placeholder="e.g. 1500 MT">
                        </div>
                    </div>
                </div>
                
                <div class="col-md-4">
                    <div class="form-group">
                        <label class="col-md-5 control-label">Trading Limits</label>
                        <div class="col-md-7">
                            <input type="text" class="form-control" 
                                   ng-model="vesselMasterBean.tradingLimits" 
                                   ng-init="vesselMasterBean.tradingLimits='International Navigating Limits (INL)'">
                        </div>
                    </div>
                </div>
            </fieldset>

            <fieldset>
                <legend>Insurance & P&I Club</legend>
                
                <!-- ROW 2 -->
                <div class="col-md-4">
                    <div class="form-group">
                        <label class="col-md-5 control-label">Insured Value (H&M)</label>
                        <div class="col-md-7">
                            <input type="text" class="form-control" 
                                   ng-model="vesselMasterBean.insuredValue" 
                                   placeholder="e.g. 10,000,000 USD">
                        </div>
                    </div>
                </div>

                <div class="col-md-4">
                    <div class="form-group">
                        <label class="col-md-5 control-label">Owner P&I Club</label>
                        <div class="col-md-7">
                            <input type="text" class="form-control" 
                                   ng-model="vesselMasterBean.ownersPIClub" 
                                   placeholder="e.g. MS Amlin Marine">
                        </div>
                    </div>
                </div>

                <div class="col-md-4">
                    <div class="form-group">
                        <label class="col-md-5 control-label">Charterer P&I Club</label>
                        <div class="col-md-7">
                            <input type="text" class="form-control" 
                                   ng-model="vesselMasterBean.charterersPIClub">
                        </div>
                    </div>
                </div>
            </fieldset>
            
            <!-- Generate Button -->
             <div class="col-md-12" style="margin-top: 20px; text-align: center;">
                 <button class="btn btn-success" data-ng-click="generateDatas()" type="button">
                  <i class="fa fa-print"></i> Generate Charter Party Agreement
                 </button>
            </div>
        </div>
    </form>
</div>